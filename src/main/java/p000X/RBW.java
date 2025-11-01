package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.Surface;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import com.facebook.videolite.transcoder.resizer.DummySurface;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.Thread;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.enums.EnumEntries;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RBW implements InterfaceC44622Kzg, Handler.Callback {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public Handler A0B;
    public InterfaceC55716RnH A0C;
    public C53733QZw A0D;
    public AbstractC52795PtV A0E;
    public C51764P1g A0F;
    public C53913QiV A0G;
    public QRI A0H;
    public InterfaceC55732RnX A0I;
    public InterfaceC55733RnY A0J;
    public InterfaceC55734RnZ A0K;
    public QZ6 A0L;
    public InterfaceC55826RqM A0M;
    public String A0N;
    public ExecutorService A0O;
    public ScheduledExecutorService A0P;
    public ScheduledFuture A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public BS1 A0U;
    public String A0V;
    public final Context A0W;
    public final ConditionVariable A0X;
    public final HandlerThread A0Y;
    public final InterfaceC56076RvQ A0Z;
    public final C53917Qif A0a;
    public final C54014Qlp A0b;
    public final InterfaceC55724RnP A0c;
    public final InterfaceC56077RvR A0d;
    public final C53926Qj3 A0e;
    public final InterfaceC55726RnR A0f;
    public final InterfaceC55877RrW A0g;
    public final QGJ A0h;
    public final QRt A0i;
    public final QL7 A0j;
    public final C53904QiK A0k;
    public final C53585QPt A0l;
    public final C53585QPt A0m;
    public final C53585QPt A0n;
    public final C53585QPt A0o;
    public final HandlerC51858P6p A0p;
    public final InterfaceC55735Rna A0q;
    public final String A0r;
    public final String A0s;
    public final Map A0t;
    public final ConcurrentHashMap A0u;
    public final boolean A0v;
    public final boolean A0w;
    public final Handler.Callback A0x;
    public final InterfaceC55918RsM A0y;
    public final File A0z;
    public final Thread.UncaughtExceptionHandler A10;
    public volatile C54094Qom A11;
    public volatile EnumC52188Pet A12;
    public volatile boolean A13;

    public RBW(Context context, InterfaceC56076RvQ interfaceC56076RvQ, InterfaceC55716RnH interfaceC55716RnH, C53917Qif c53917Qif, InterfaceC55724RnP interfaceC55724RnP, InterfaceC56077RvR interfaceC56077RvR, InterfaceC55726RnR interfaceC55726RnR, InterfaceC55877RrW interfaceC55877RrW, InterfaceC55918RsM interfaceC55918RsM, QRt qRt, QL7 ql7, InterfaceC55735Rna interfaceC55735Rna, File file, String str, String str2, Map map) {
        String strA03 = str2;
        C24750yX.A0G(context, 1);
        AbstractC22363AkO.A0u(2, str, interfaceC56077RvR, interfaceC55726RnR, interfaceC55877RrW);
        C24750yX.A0G(interfaceC55735Rna, 7);
        AbstractC165617oR.A1W(c53917Qif, 9, interfaceC55724RnP);
        this.A0W = context;
        this.A0r = str;
        this.A0i = qRt;
        this.A0d = interfaceC56077RvR;
        this.A0f = interfaceC55726RnR;
        this.A0g = interfaceC55877RrW;
        this.A0q = interfaceC55735Rna;
        this.A0j = ql7;
        this.A0a = c53917Qif;
        this.A0z = file;
        this.A0y = interfaceC55918RsM;
        this.A0c = interfaceC55724RnP;
        this.A0Z = interfaceC56076RvQ;
        this.A0C = interfaceC55716RnH;
        C53734QZx c53734QZx = new C53734QZx();
        c53734QZx.A0C = ql7.A05;
        c53734QZx.A0A = ql7.A04;
        c53734QZx.A01 = ql7.A01;
        c53734QZx.A0B = ql7.A03;
        c53734QZx.A0O = ql7.A0E;
        c53734QZx.A03 = ql7.A02;
        c53734QZx.A0G = ql7.A0A;
        C53692QXa c53692QXa = new C53692QXa();
        c53692QXa.A08 = c53734QZx;
        c53692QXa.A0A = ql7.A0B;
        c53692QXa.A09 = ql7.A09;
        c53692QXa.A0D = ql7.A0D;
        c53692QXa.A07 = ql7.A07;
        c53692QXa.A0Q = ql7.A0F;
        c53692QXa.A0I = ql7.A00;
        C52400Pmg c52400Pmg = ql7.A0C;
        if (c52400Pmg != null) {
            c53692QXa.A0C = c52400Pmg;
        }
        this.A0L = new QZ6(c53692QXa);
        this.A0X = new ConditionVariable();
        this.A0u = AbstractC50863Ofy.A15();
        strA03 = (str2 == null || !this.A0L.A0E.A0p()) ? C24750yX.A03(UUID.randomUUID()) : strA03;
        this.A0s = strA03;
        this.A0e = new C53926Qj3();
        this.A00 = 1.0f;
        this.A0l = new C53585QPt(10);
        this.A0o = new C53585QPt(10);
        this.A0m = new C53585QPt(10);
        this.A0n = new C53585QPt(10);
        this.A08 = -1L;
        this.A0U = new BS1(null, 1023);
        this.A0t = AnonymousClass001.A0w();
        this.A12 = EnumC52188Pet.A0A;
        C54136Qpz c54136Qpz = C54136Qpz.A00;
        this.A0x = c54136Qpz;
        C54995RWd c54995RWd = new C54995RWd(this, 1);
        this.A10 = c54995RWd;
        this.A0b = new C54014Qlp(interfaceC56076RvQ, str, strA03, map);
        Looper looperMyLooper = Looper.myLooper();
        this.A0B = new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, c54136Qpz);
        HandlerThread handlerThreadA08 = AbstractC93744aC.A08("mediacomposition-player", -16);
        this.A0Y = handlerThreadA08;
        Looper looperA0L = AbstractC50863Ofy.A0L(handlerThreadA08);
        if (looperA0L == null) {
            throw AnonymousClass001.A0O();
        }
        C51173OlY c51173OlY = new C51173OlY(this, 4);
        C51173OlY c51173OlY2 = new C51173OlY(this, 5);
        HandlerC51858P6p handlerC51858P6p = new HandlerC51858P6p(looperA0L, this);
        ((HandlerC51348OrR) handlerC51858P6p).A00 = c54995RWd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        handlerC51858P6p.A00 = c54995RWd;
        handlerC51858P6p.A02 = c51173OlY;
        handlerC51858P6p.A01 = c51173OlY2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0p = handlerC51858P6p;
        if (this.A0L.A09.A01()) {
            this.A0O = c53917Qif.A02(C0RG.A0B, c54995RWd);
        }
        boolean zA0z = this.A0L.A0E.A0z();
        this.A0w = zA0z;
        if (zA0z) {
            NF4.A03.A02 = false;
        }
        QSX qsx = this.A0L.A0E;
        if (qsx.A0o()) {
            C53904QiK c53904QiK = new C53904QiK();
            c53904QiK.A0K = strA03;
            c53904QiK.A0J = qsx;
            c53904QiK.A0F = new RXZ(100);
            c53904QiK.A0G = new RXZ(10);
            c53904QiK.A0H = new RXZ(10);
            c53904QiK.A0E = new RXZ(200);
            c53904QiK.A0N = AbstractC36435HSq.A1K(false);
            c53904QiK.A0M = AbstractC36435HSq.A1K(false);
            c53904QiK.A0D = 35L;
            c53904QiK.A03 = 100L;
            c53904QiK.A01 = 200L;
            C52719PsB c52719PsB = new C52719PsB();
            c52719PsB.A06 = 35L;
            c52719PsB.A00 = -1;
            c52719PsB.A0A = AnonymousClass001.A0u(6);
            c52719PsB.A09 = AnonymousClass001.A0u(5);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c53904QiK.A0I = c52719PsB;
            c53904QiK.A04 = -1L;
            c53904QiK.A05 = -1L;
            c53904QiK.A06 = -1L;
            c53904QiK.A0L = AnonymousClass001.A0t();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0k = c53904QiK;
        } else {
            this.A0k = null;
        }
        QZ6 qz6 = this.A0L;
        this.A0v = qz6.A0E.A0l();
        this.A0U = new BS1(new BT2(qz6.A0C, 3), 1022);
        A0F(this, "logPlayerCreated", new Object[0]);
        C54014Qlp.A01(this.A0b, C18M.A00(1532), null);
        this.A0h = new QGJ(this);
    }

    public static int A00(RBW rbw, C54094Qom c54094Qom, Map map) {
        C52885Pv7 c52885Pv7 = c54094Qom.A0W;
        P1J p1jA00 = c52885Pv7.A00();
        P14 p14A02 = c52885Pv7.A02();
        int i = p1jA00.A02;
        P1K p1k = (P1K) p1jA00.A00;
        int i2 = p1jA00.A01;
        int i3 = p1jA00.A05;
        int i4 = p1jA00.A04;
        int i5 = p1jA00.A03;
        Integer num = (Integer) p1jA00.A06;
        int i6 = p14A02.A0A;
        int i7 = p14A02.A0B;
        int i8 = p14A02.A07;
        Integer num2 = p14A02.A0D;
        int i9 = p14A02.A02;
        int i10 = p14A02.A00;
        int i11 = p14A02.A01;
        C24750yX.A0G(p1k, 2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A06(null, p1k, rbw, num, num2, map, i10, -1, -1, i2, i, i11, i5, i9, i4, i3, i6, i7, i8);
        return i6;
    }

    public static String A01(Object obj, Object obj2, Map map, int i) {
        map.put(obj, obj2);
        return String.valueOf(i);
    }

    private final HashMap A02() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("current_position_ms", String.valueOf(TimeUnit.NANOSECONDS.toMillis(Ahq())));
        mapA0w.put(TraceFieldType.CurrentState, this.A12.toString());
        mapA0w.put("avg_media_composition_update_time_ms", String.valueOf(this.A0l.A00()));
        mapA0w.put("update_media_effect_time_ms", String.valueOf(this.A0o.A00()));
        mapA0w.put("release_player_resources_time_ms", String.valueOf(this.A06));
        mapA0w.put("update_all_effects_time_ms", String.valueOf(this.A0m.A00()));
        mapA0w.put("update_audio_effects_time_ms", String.valueOf(this.A0n.A00()));
        mapA0w.put("overall_audio_volume", String.valueOf(this.A00));
        mapA0w.put("number_of_video_segments", String.valueOf(this.A05));
        mapA0w.put("number_of_audio_segments", String.valueOf(this.A02));
        mapA0w.put("number_of_mixed_segments", String.valueOf(this.A04));
        String str = this.A0V;
        if (str != null) {
            mapA0w.put("applied_effect_id", str);
        }
        mapA0w.put("number_of_delayed_frames", String.valueOf(this.A03));
        return mapA0w;
    }

    private final void A03() {
        A0F(this, "cleanupCodecState", C18N.A1Z());
        QZR qzr = new QZR();
        if (!this.A0L.A0E.A11()) {
            try {
                A04();
            } catch (Throwable th) {
                QZR.A00(qzr, th);
                A0M("cleanupVideoEncoderSafely", th);
            }
            this.A0M = null;
            this.A0H = null;
        }
        try {
            C54094Qom c54094Qom = this.A11;
            if (c54094Qom != null) {
                c54094Qom.A0N();
            }
        } catch (Throwable th2) {
            A0F(this, "cleanupCodecState: mMultipleTrackCoordinatorRealtime.releasePlayer Exception=%s", th2);
            QZR.A00(qzr, th2);
            A0M("cleanup", th2);
        }
        this.A11 = null;
        try {
            qzr.A02();
        } catch (Throwable th3) {
            A0F(this, "cleanupCodecState: context Exception=%s", th3);
            A0G(this, th3);
        }
    }

    private final void A04() {
        A0F(this, "cleanupVideoEncoderSafely", C18N.A1Z());
        QRI qri = this.A0H;
        if (qri != null) {
            Iterator itA12 = AnonymousClass001.A12(qri.A0D);
            while (itA12.hasNext()) {
                AbstractC50865Og0.A0V(itA12).AUb();
            }
        }
        this.A0H = null;
    }

    private final void A05() {
        A0F(this, "playInternal", new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (A0R()) {
                EnumC52188Pet enumC52188Pet = this.A12;
                EnumC52188Pet enumC52188Pet2 = EnumC52188Pet.A05;
                if (enumC52188Pet != enumC52188Pet2) {
                    A0F(this, "onPlaybackStarted", new Object[0]);
                    this.A0A = System.currentTimeMillis();
                    C53904QiK c53904QiK = this.A0k;
                    if (c53904QiK != null) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        c53904QiK.A0M.set(true);
                        c53904QiK.A06 = -1L;
                        c53904QiK.A05 = jCurrentTimeMillis2;
                        C53904QiK.A01(c53904QiK, -12L);
                    }
                    A0J(enumC52188Pet2);
                    A0P(false);
                }
            }
        } finally {
            long jA0K = AbstractC50863Ofy.A0K(jCurrentTimeMillis);
            HashMap mapA02 = A02();
            AbstractC44810L6p.A1N("media_player_start_time_ms", mapA02, jA0K);
            String str = this.A0e.A0J;
            if (str != null) {
                mapA02.put("decoder_debug_info", str);
            }
            A0F(this, "playInternal logPlay params=%s", mapA02);
            C54014Qlp.A01(this.A0b, "media_player_play", mapA02);
        }
    }

    public static void A06(P1K p1k, P1K p1k2, RBW rbw, Integer num, Integer num2, Map map, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        map.put("max_time_to_render_first_frame_during_seek", A01("avg_time_to_render_first_frame_during_seek", A01("avg_time_to_seek_ms", String.valueOf(i5), map, i4), map, i9));
        map.put("good_seeks", String.valueOf(p1k2.A02));
        map.put("acceptable_seeks", String.valueOf(p1k2.A00));
        map.put("bad_seeks", String.valueOf(p1k2.A01));
        map.put("bad_seek_ceiling_ms", A01("acceptable_seek_ceiling_ms", A01("good_seek_ceiling_ms", A01("very_bad_seeks", String.valueOf(p1k2.A03), map, i8), map, i), map, i6));
        if (i10 > 0) {
            map.put("min_time_to_render_first_frame_during_seek", String.valueOf(i10));
        }
        if (i7 > 0) {
            map.put("rendered_frames_per_seek_second", String.valueOf(i7));
        }
        if (num != null) {
            map.put("rendered_frames_per_seek_second_bucket", AbstractC53228Q8b.A00(num));
        }
        map.put("seek_reason", C24750yX.A04(num2 != null ? AbstractC53229Q8c.A00(num2) : StrictModeDI.empty));
        if (p1k != null) {
            map.put("good_seek_fps", String.valueOf(p1k.A02));
            map.put("acceptable_seek_fps", String.valueOf(p1k.A00));
            map.put("bad_seek_fps", String.valueOf(p1k.A01));
            map.put("very_bad_seek_fps", String.valueOf(p1k.A03));
        }
        if (i3 > 0) {
            rbw.A0t.put("avg_max_time_to_render_frame_during_seek", String.valueOf(i3));
        }
        if (i2 > 0) {
            rbw.A0t.put("avg_rendered_frames_per_seek_second", String.valueOf(i2));
        }
        map.put("total_seek_calls", A01("total_rendered_frames_during_seek", A01("total_seek_duration", String.valueOf(i11), map, i12), map, i13));
    }

    private final void A07(InterfaceC55820RqG interfaceC55820RqG, InterfaceC55821RqH interfaceC55821RqH, String str) {
        A0F(this, "doSendRendererEvent", new Object[0]);
        QRI qri = this.A0H;
        if (qri != null) {
            this.A0V = str;
            A0F(this, "doSendRendererEvent: rendererEvent=%s", interfaceC55820RqG);
            C54014Qlp c54014Qlp = this.A0b;
            String strName = interfaceC55820RqG.BLR().name();
            HashMap mapA02 = A02();
            C24750yX.A0G(strName, 0);
            mapA02.put("render_event", strName);
            C54014Qlp.A01(c54014Qlp, "media_player_send_render_event", mapA02);
            Iterator itA12 = AnonymousClass001.A12(qri.A0D);
            while (itA12.hasNext()) {
                InterfaceC56024RuU interfaceC56024RuU = ((C54578RBn) C18P.A0g(itA12)).A00;
                if (interfaceC55821RqH != null) {
                    if (interfaceC56024RuU == null) {
                        throw AnonymousClass001.A0O();
                    }
                    interfaceC56024RuU.CvW(interfaceC55820RqG, interfaceC55821RqH);
                } else {
                    if (interfaceC56024RuU == null) {
                        throw AnonymousClass001.A0O();
                    }
                    interfaceC56024RuU.CvV(interfaceC55820RqG);
                }
            }
            if (this.A12 == EnumC52188Pet.A03 && this.A0L.A0E.A1I()) {
                this.A0p.post(new RunnableC54900RRz(this, qri));
            }
        }
    }

    private final void A08(C54044Qmv c54044Qmv, int i, long j) {
        C54014Qlp c54014Qlp = this.A0b;
        long millis = TimeUnit.NANOSECONDS.toMillis(j);
        HashMap mapA02 = A02();
        C24750yX.A0G(c54044Qmv, 0);
        AbstractC93744aC.A1M(c54044Qmv, "media_composition", mapA02);
        AbstractC44810L6p.A1N("target_position_ms", mapA02, millis);
        AbstractC44810L6p.A1M("media_composition_update_time_ms", mapA02, i);
        mapA02.put("media_composition_hash", c54044Qmv.A0A());
        C54014Qlp.A01(c54014Qlp, C18M.A00(1538), mapA02);
    }

    private final void A09(Pf0 pf0) {
        this.A0p.A00(pf0.ordinal());
    }

    private final void A0A(Pf0 pf0, Object obj, long j) {
        if (this.A12 == EnumC52188Pet.A08) {
            String strName = pf0.name();
            A0E(this, AbstractC10760Rg.A0k("sendMessage player already released. ", strName, " failed."));
            A0I(this, C18O.A0X("Player already released. ", strName, " failed."), false);
        } else {
            HandlerC51858P6p handlerC51858P6p = this.A0p;
            Message messageObtainMessage = handlerC51858P6p.obtainMessage(pf0.ordinal(), obj);
            C24750yX.A0C(messageObtainMessage);
            handlerC51858P6p.sendMessageDelayed(messageObtainMessage, j);
        }
    }

    private final void A0B(C53542QNh c53542QNh, boolean z) {
        C54094Qom c54094Qom;
        Long l;
        A0F(this, "doSeek: seekInfo=%s", c53542QNh);
        try {
            if (A0R()) {
                EnumC52188Pet enumC52188Pet = this.A12;
                EnumC52188Pet enumC52188Pet2 = EnumC52188Pet.A05;
                boolean z2 = enumC52188Pet == enumC52188Pet2;
                A0J(EnumC52188Pet.A09);
                C54094Qom c54094Qom2 = this.A11;
                if (c54094Qom2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                long jLongValue = (c53542QNh.A02.A11 == null || (l = c53542QNh.A01) == null) ? 0L : l.longValue();
                C51764P1g c51764P1g = this.A0F;
                if (c51764P1g == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c54094Qom2.A0R(c53542QNh.A00, (long) Math.min((long) Math.max(jLongValue, c51764P1g.A02(r7)), c51764P1g.A01(r7)), c51764P1g.A01(TimeUnit.MICROSECONDS), !z2, z);
                if (!z2) {
                    enumC52188Pet2 = EnumC52188Pet.A03;
                }
                A0J(enumC52188Pet2);
                if (z2) {
                    c54094Qom = this.A11;
                    if (c54094Qom == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                } else {
                    C54094Qom.A0F("pausePlayback", C18N.A1Z());
                    C54094Qom.A0B(c54094Qom2, c54094Qom2.A0p);
                    C54033Qme c54033Qme = c54094Qom2.A0E;
                    if (c54033Qme != null) {
                        AbstractC50863Ofy.A1H(c54033Qme.A0D, 6);
                    }
                    c54094Qom = this.A11;
                    if (c54094Qom == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                }
            } else {
                c54094Qom = this.A11;
                if (c54094Qom == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
            }
            if (c54094Qom.A0S()) {
                HashMap mapA02 = A02();
                AbstractC44810L6p.A1M("media_player_seek_time_ms", mapA02, A00(this, c54094Qom, mapA02));
                C54014Qlp c54014Qlp = this.A0b;
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.putAll(mapA02);
                mapA0w.put("seek_stats", C54014Qlp.A00(mapA0w));
                C54014Qlp.A01(c54014Qlp, "media_player_seek", mapA0w);
            }
        } catch (Throwable th) {
            C54094Qom c54094Qom3 = this.A11;
            if (c54094Qom3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (c54094Qom3.A0S()) {
                HashMap mapA022 = A02();
                AbstractC44810L6p.A1M("media_player_seek_time_ms", mapA022, A00(this, c54094Qom3, mapA022));
                C54014Qlp c54014Qlp2 = this.A0b;
                HashMap mapA0w2 = AnonymousClass001.A0w();
                mapA0w2.putAll(mapA022);
                mapA0w2.put("seek_stats", C54014Qlp.A00(mapA0w2));
                C54014Qlp.A01(c54014Qlp2, "media_player_seek", mapA0w2);
            }
            throw th;
        }
    }

    public static final void A0C(RBW rbw) {
        QRI qri;
        if (rbw.A12 != EnumC52188Pet.A03 || (qri = rbw.A0H) == null) {
            return;
        }
        C54094Qom c54094Qom = rbw.A11;
        if (c54094Qom == null) {
            throw AnonymousClass001.A0O();
        }
        qri.A01(c54094Qom.A0K());
    }

    public static final void A0D(RBW rbw) {
        C53733QZw c53733QZw;
        try {
            String str = rbw.A0r;
            C54044Qmv c54044Qmv = rbw.A0L.A0C;
            if (c54044Qmv != null && (c53733QZw = rbw.A0D) != null) {
                InterfaceC55875RrU interfaceC55875RrU = rbw.A0j.A08;
                if (interfaceC55875RrU == null) {
                    throw AnonymousClass001.A0H("Temp file provider is null");
                }
                File fileA00 = C53698QXm.A00(interfaceC55875RrU, str);
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                jSONObjectA15.put("mediaComposition", c54044Qmv.A0G());
                jSONObjectA15.put("mediaMetadata", c53733QZw.A00());
                try {
                    FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileA00);
                    try {
                        fileOutputStreamA0b.write(AbstractC44812L6r.A1Z(C24750yX.A03(jSONObjectA15)));
                        fileOutputStreamA0b.close();
                        fileA00.getCanonicalPath();
                        fileA00.getCanonicalPath();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            C0GM.A00(fileOutputStreamA0b, th);
                            throw th2;
                        }
                    }
                } catch (Exception e) {
                    fileA00.getCanonicalPath();
                }
            }
        } catch (Throwable th3) {
            A0F(rbw, "Failed to save media composition spec for media accuracy", th3);
        }
    }

    public static void A0E(RBW rbw, String str) {
        A0F(rbw, str, new Object[0]);
    }

    public static final void A0F(RBW rbw, String str, Object... objArr) {
        AbstractC53801QbX.A02("FBMediaCompositionPlayer", AbstractC10760Rg.A0n("mPlayerSessionId: ", rbw.A0s, str, ' '), Arrays.copyOf(objArr, objArr.length));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0077  */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0Fu] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.AbstractMap, java.util.LinkedHashMap, java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0G(RBW rbw, Throwable th) {
        int size;
        ?? A0E;
        HashMap mapA02 = rbw.A02();
        String str = rbw.A0N;
        if (str != null) {
            mapA02.put("debug_message", str);
        }
        C54094Qom c54094Qom = rbw.A11;
        if (c54094Qom != null) {
            AbstractMap abstractMapA10 = AbstractC50863Ofy.A10(PfR.A05, c54094Qom.A0T.A01);
            size = abstractMapA10 != null ? abstractMapA10.size() : 0;
        }
        AbstractC44810L6p.A1M("video_tracks_count", mapA02, size);
        C54094Qom c54094Qom2 = rbw.A11;
        if (c54094Qom2 != null) {
            C53752QaJ c53752QaJ = c54094Qom2.A0T;
            A0E = C18N.A10();
            ConcurrentHashMap concurrentHashMap = c53752QaJ.A01;
            PfR pfR = PfR.A05;
            AbstractMap abstractMapA102 = AbstractC50863Ofy.A10(pfR, concurrentHashMap);
            AbstractMap abstractMapA103 = AbstractC50863Ofy.A10(pfR, c53752QaJ.A00);
            if (abstractMapA102 != null && abstractMapA103 != null) {
                Iterator itA10 = AnonymousClass001.A10(abstractMapA102);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    Object key = entryA13.getKey();
                    Object value = entryA13.getValue();
                    if (abstractMapA103.get(key) != null) {
                        if (value == null) {
                            throw AnonymousClass001.A0O();
                        }
                        String strA0r = AbstractC50865Og0.A0r(value);
                        if (strA0r == null) {
                            strA0r = "Unknown";
                        }
                        C18N.A1N(strA0r, A0E, C18P.A03(AbstractC50863Ofy.A0j(strA0r, A0E)) + 1);
                    }
                }
            }
        } else {
            A0E = C05A.A0E();
        }
        String stackTraceString = "";
        mapA02.put("demux_decode_wrappers_type_count", AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", A0E.entrySet(), C55339Rfv.A00, -1));
        A0F(rbw, "logPlayerError: Exception=%s, map=%s", th, mapA02);
        C54014Qlp c54014Qlp = rbw.A0b;
        if (th != null) {
            stackTraceString = Log.getStackTraceString(th);
            C24750yX.A0F(stackTraceString);
        }
        mapA02.put("error_trace", stackTraceString);
        C54014Qlp.A01(c54014Qlp, C18M.A00(1533), mapA02);
        C53904QiK c53904QiK = rbw.A0k;
        if (c53904QiK != null) {
            C53904QiK.A01(c53904QiK, -5L);
        }
    }

    public static final void A0H(RBW rbw, Throwable th) {
        EnumC52176Peg enumC52176Peg;
        A0F(rbw, "onPlaybackException: e=%s", th);
        EnumC52188Pet enumC52188Pet = rbw.A12;
        A0F(rbw, "onPlaybackStopped", new Object[0]);
        rbw.A0A = 0L;
        C53904QiK c53904QiK = rbw.A0k;
        if (c53904QiK != null) {
            c53904QiK.A06 = -1L;
            C53904QiK.A01(c53904QiK, -14L);
        }
        if (th instanceof CancellationException) {
            return;
        }
        if (rbw.A0L.A0E.A0a()) {
            Throwable th2 = th;
            C24750yX.A0G(th, 0);
            while (true) {
                Throwable cause = th2.getCause();
                if (cause == null || th2 == cause) {
                    break;
                } else {
                    th2 = cause;
                }
            }
            if (th2 instanceof InterruptedException) {
                return;
            }
        }
        A0G(rbw, th);
        rbw.A0J(EnumC52188Pet.A02);
        InterfaceC55732RnX interfaceC55732RnX = rbw.A0I;
        if (interfaceC55732RnX != null) {
            Throwable cause2 = th;
            C24750yX.A0G(th, 0);
            while (true) {
                if (cause2 instanceof C52307PkM) {
                    enumC52176Peg = ((C52307PkM) cause2).errorType;
                    break;
                } else {
                    if (cause2 instanceof C55183Rc3) {
                        enumC52176Peg = ((C55183Rc3) cause2).errorType;
                        break;
                    }
                    cause2 = cause2.getCause();
                    if (cause2 == null) {
                        enumC52176Peg = EnumC52176Peg.A07;
                        break;
                    }
                }
            }
            Handler handler = rbw.A0B;
            if (handler != null) {
                handler.post(new RVR(rbw, interfaceC55732RnX, enumC52188Pet, enumC52176Peg, th));
            }
        }
        if (rbw.A0w) {
            NP0 np0 = NP0.A09;
            String str = np0.A05;
            np0.A06(str, "player", str);
            np0.A05(np0.A05, "player");
        }
    }

    public static final void A0I(RBW rbw, Throwable th, boolean z) {
        String stackTraceString;
        HashMap mapA02 = rbw.A02();
        String str = rbw.A0N;
        if (str != null) {
            mapA02.put("debug_message", str);
        }
        A0F(rbw, "logPlayerWarning: Exception=%s, map=%s", th, mapA02);
        C54014Qlp c54014Qlp = rbw.A0b;
        if (th == null) {
            stackTraceString = "";
        } else {
            stackTraceString = Log.getStackTraceString(th);
            C24750yX.A0F(stackTraceString);
        }
        mapA02.put(z ? "debug_error_trace" : "error_trace", stackTraceString);
        C54014Qlp.A01(c54014Qlp, C18M.A00(1539), mapA02);
    }

    private final void A0J(EnumC52188Pet enumC52188Pet) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("setPlaybackState state: ");
        sbA0k.append(enumC52188Pet);
        sbA0k.append(" mState: ");
        A0E(this, AnonymousClass001.A0b(this.A12, sbA0k));
        if (this.A12 != enumC52188Pet) {
            EnumC52188Pet enumC52188Pet2 = this.A12;
            this.A12 = enumC52188Pet;
            InterfaceC55734RnZ interfaceC55734RnZ = this.A0K;
            if (interfaceC55734RnZ != null) {
                Handler handler = this.A0B;
                if (handler == null) {
                    throw AnonymousClass001.A0O();
                }
                handler.post(new RU8(interfaceC55734RnZ, enumC52188Pet2, enumC52188Pet));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:255:0x0176 A[Catch: all -> 0x0405, TryCatch #4 {all -> 0x0405, blocks: (B:217:0x0026, B:219:0x007c, B:223:0x009c, B:225:0x00a1, B:363:0x03df, B:364:0x03e2, B:226:0x00a6, B:230:0x00af, B:231:0x00ec, B:233:0x0108, B:235:0x010c, B:236:0x0115, B:237:0x011c, B:239:0x0122, B:241:0x0147, B:242:0x014b, B:253:0x0166, B:255:0x0176, B:257:0x017a, B:259:0x0182, B:260:0x018d, B:262:0x0193, B:264:0x019b, B:265:0x019f, B:267:0x01a3, B:285:0x021e, B:320:0x02a9, B:321:0x02b0, B:323:0x02cf, B:325:0x02f4, B:326:0x02f6, B:343:0x0367, B:345:0x036e, B:347:0x0381, B:346:0x037b, B:342:0x0364, B:366:0x0400, B:367:0x0404, B:269:0x01ad, B:271:0x01e5, B:273:0x01e9, B:275:0x01ed, B:277:0x01f1, B:279:0x01f5, B:281:0x01f9, B:283:0x0208, B:284:0x0219, B:286:0x0227, B:288:0x0234, B:289:0x024a, B:310:0x0282, B:312:0x0285, B:313:0x0288, B:316:0x0290, B:318:0x0294, B:357:0x03cd, B:359:0x03d3, B:361:0x03d5, B:362:0x03da, B:252:0x015c, B:247:0x0154, B:248:0x0158, B:365:0x03e3, B:328:0x030a, B:330:0x0310, B:332:0x031a, B:333:0x0331, B:335:0x0349, B:336:0x034c, B:338:0x0356, B:340:0x035a, B:290:0x024b, B:292:0x024f, B:308:0x027f, B:294:0x0259, B:295:0x025d, B:297:0x0261, B:299:0x0265, B:301:0x0269, B:303:0x026e, B:305:0x0272, B:307:0x0278), top: B:385:0x0026, inners: #2, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x03da A[Catch: all -> 0x0405, TryCatch #4 {all -> 0x0405, blocks: (B:217:0x0026, B:219:0x007c, B:223:0x009c, B:225:0x00a1, B:363:0x03df, B:364:0x03e2, B:226:0x00a6, B:230:0x00af, B:231:0x00ec, B:233:0x0108, B:235:0x010c, B:236:0x0115, B:237:0x011c, B:239:0x0122, B:241:0x0147, B:242:0x014b, B:253:0x0166, B:255:0x0176, B:257:0x017a, B:259:0x0182, B:260:0x018d, B:262:0x0193, B:264:0x019b, B:265:0x019f, B:267:0x01a3, B:285:0x021e, B:320:0x02a9, B:321:0x02b0, B:323:0x02cf, B:325:0x02f4, B:326:0x02f6, B:343:0x0367, B:345:0x036e, B:347:0x0381, B:346:0x037b, B:342:0x0364, B:366:0x0400, B:367:0x0404, B:269:0x01ad, B:271:0x01e5, B:273:0x01e9, B:275:0x01ed, B:277:0x01f1, B:279:0x01f5, B:281:0x01f9, B:283:0x0208, B:284:0x0219, B:286:0x0227, B:288:0x0234, B:289:0x024a, B:310:0x0282, B:312:0x0285, B:313:0x0288, B:316:0x0290, B:318:0x0294, B:357:0x03cd, B:359:0x03d3, B:361:0x03d5, B:362:0x03da, B:252:0x015c, B:247:0x0154, B:248:0x0158, B:365:0x03e3, B:328:0x030a, B:330:0x0310, B:332:0x031a, B:333:0x0331, B:335:0x0349, B:336:0x034c, B:338:0x0356, B:340:0x035a, B:290:0x024b, B:292:0x024f, B:308:0x027f, B:294:0x0259, B:295:0x025d, B:297:0x0261, B:299:0x0265, B:301:0x0269, B:303:0x026e, B:305:0x0272, B:307:0x0278), top: B:385:0x0026, inners: #2, #8 }] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A0K(Long l) {
        int i;
        C54044Qmv c54044Qmv;
        InterfaceC55826RqM interfaceC55826RqM;
        Context context;
        C53734QZx c53734QZx;
        QSX qsx;
        boolean z;
        ExecutorService executorService;
        QZ6 qz6;
        C54044Qmv c54044Qmv2;
        File fileCreateTempFile;
        if (l != null) {
            A0F(this, "doPrepare: seekToPositionNs=%d", l);
        } else {
            A0E(this, "doPrepare: seekToPositionNs=null");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap mapA0w = AnonymousClass001.A0w();
        try {
            A0J(EnumC52188Pet.A06);
            AbstractC53794QbQ.A01("FbMediaCompositionPlayer.reversal");
            Context context2 = this.A0W;
            InterfaceC56077RvR interfaceC56077RvR = this.A0d;
            InterfaceC55918RsM interfaceC55918RsM = this.A0y;
            InterfaceC55726RnR interfaceC55726RnR = this.A0f;
            InterfaceC55877RrW interfaceC55877RrW = this.A0g;
            C54583RBs c54583RBs = new C54583RBs();
            QZ6 qz62 = this.A0L;
            C53917Qif c53917Qif = this.A0a;
            C53913QiV c53913QiV = new C53913QiV(context2, c53917Qif, null, interfaceC56077RvR, interfaceC55726RnR, interfaceC55877RrW, interfaceC55918RsM, c54583RBs, qz62, this.A0z, C0RG.A00);
            this.A0G = c53913QiV;
            C54044Qmv c54044QmvA02 = c53913QiV.A02(null, false);
            c54044QmvA02.A0H();
            AbstractC53794QbQ.A00();
            QRt qRt = this.A0i;
            if (qRt == null) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH, HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT, Bitmap.Config.ARGB_8888);
                C24750yX.A0C(bitmapCreateBitmap);
                try {
                    try {
                        fileCreateTempFile = File.createTempFile("dummy", ".jpg");
                        try {
                            FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileCreateTempFile);
                            try {
                                bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 60, fileOutputStreamA0b);
                                fileOutputStreamA0b.close();
                            } catch (Exception unused) {
                                fileOutputStreamA0b.close();
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    fileOutputStreamA0b.close();
                                } catch (IOException unused2) {
                                }
                                bitmapCreateBitmap.recycle();
                                throw th;
                            }
                        } catch (IOException | Exception unused3) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception unused4) {
                    fileCreateTempFile = null;
                }
                bitmapCreateBitmap.recycle();
                C53897QiD c53897QiD = new C53897QiD(fileCreateTempFile);
                c53897QiD.A02 = AbstractC54082QoB.A02(interfaceC56077RvR, PfR.A02, c54044QmvA02);
                C52891PvD c52891PvDA00 = c53897QiD.A00();
                C53763Qaa c53763QaaA06 = c54044QmvA02.A06();
                PfR pfR = PfR.A05;
                c53763QaaA06.A03.remove(pfR);
                c53763QaaA06.A00.remove(pfR);
                c53763QaaA06.A02.remove(pfR);
                c53763QaaA06.A01.remove(pfR);
                AbstractC36438HSt.A1U(c53763QaaA06, new C53936QjG(pfR, 0L), c52891PvDA00);
                c54044QmvA02 = new C54044Qmv(c53763QaaA06);
            }
            QZ6 qz6A00 = QZ6.A00(c54044QmvA02, this.A0L);
            this.A0L = qz6A00;
            long jA03 = AbstractC54082QoB.A03(interfaceC56077RvR, PfR.A05, c54044QmvA02, qz6A00.A0E.A2I());
            this.A07 = jA03;
            if (jA03 <= 0) {
                throw AnonymousClass001.A0L(C18N.A0x(Locale.US, "media composition duration is invalid: %d, normalized media composition is %s", Arrays.copyOf(new Object[]{Long.valueOf(jA03), c54044QmvA02.toString()}, 2)));
            }
            C51764P1g c51764P1g = this.A0F;
            if (c51764P1g == null) {
                c51764P1g = new C51764P1g(TimeUnit.MICROSECONDS, 0L, jA03);
            }
            this.A0F = c51764P1g;
            A0E(this, "doPrepare initialize");
            try {
                qz6 = this.A0L;
                c54044Qmv2 = qz6.A0C;
                try {
                } catch (Exception e) {
                    e = e;
                }
            } catch (Exception e2) {
                e = e2;
            }
            if (c54044Qmv2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C53733QZw c53733QZwA00 = AbstractC53803QbZ.A00(new C54549RAk(), interfaceC56077RvR, c54044Qmv2, false, false, false, qz6.A0E.A2I(), this.A0L.A0E.A1t());
            this.A0D = c53733QZwA00;
            try {
                mapA0w.put("media_metadata", String.valueOf(c53733QZwA00));
                i = 1;
            } catch (Exception e3) {
                e = e3;
                i = 1;
                A0F(this, "doPrepare: Exception=%s", e);
                A0F(this, "initialize", new Object[0]);
                A03();
                QZ6 qz63 = this.A0L;
                c54044Qmv = qz63.A0C;
                if (c54044Qmv != null) {
                }
            }
            A0F(this, "initialize", new Object[0]);
            A03();
            QZ6 qz632 = this.A0L;
            c54044Qmv = qz632.A0C;
            if (c54044Qmv != null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            QRI qri = this.A0H;
            if (qri != null) {
                QSX qsx2 = qz632.A0E;
                if (qsx2.A11()) {
                    qri.A02(this.A0D, c54044Qmv, qsx2);
                    Iterator itA12 = AnonymousClass001.A12(qri.A0D);
                    while (itA12.hasNext()) {
                        InterfaceC56024RuU interfaceC56024RuU = AbstractC50865Og0.A0V(itA12).A00;
                        if (interfaceC56024RuU != null) {
                            interfaceC56024RuU.DIS(c54044Qmv);
                        }
                    }
                }
            }
            if (this.A0M == null || !this.A0L.A0E.A11()) {
                InterfaceC55826RqM interfaceC55826RqMAJN = this.A0q.AJN(c54044Qmv, false);
                this.A0M = interfaceC55826RqMAJN;
                QZ6 qz64 = this.A0L;
                QRI qri2 = new QRI(context2, qz64.A0A, qRt, qz64.A0D, this.A0k, qz64.A0E, interfaceC55826RqMAJN, null);
                this.A0H = qri2;
                qri2.A02(this.A0D, c54044Qmv, this.A0L.A0E);
                QRI qri3 = this.A0H;
                if (qri3 != null && (interfaceC55826RqM = qri3.A0C) != null && (context = qri3.A06) != null && (c53734QZx = qri3.A07) != null && (qsx = qri3.A0B) != null && qri3.A09 != null) {
                    QRt qRt2 = qri3.A08;
                    InterfaceC56014RuK interfaceC56014RuKAKF = interfaceC55826RqM.AKF();
                    C24750yX.A0K(interfaceC56014RuKAKF, "null cannot be cast to non-null type com.facebook.videolite.transcoder.resizer.VideoTranscoderJBMR2.VideoEncoderJBMR2");
                    C54578RBn c54578RBn = (C54578RBn) interfaceC56014RuKAKF;
                    if (qRt2 != null) {
                        c54578RBn.A00(context, qRt2.A00(qsx), c53734QZx, qRt2, qsx);
                    } else {
                        HandlerThreadC51368Oro handlerThreadC51368Oro = new HandlerThreadC51368Oro();
                        DummySurface.A02 = qsx;
                        Looper looperA0L = AbstractC50863Ofy.A0L(handlerThreadC51368Oro);
                        if (looperA0L == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        Handler handler = new Handler(looperA0L, handlerThreadC51368Oro);
                        handlerThreadC51368Oro.A00 = handler;
                        RWV rwv = new RWV();
                        rwv.A04 = handler;
                        rwv.A05 = new int[i];
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        handlerThreadC51368Oro.A02 = rwv;
                        synchronized (handlerThreadC51368Oro) {
                            try {
                                Handler handler2 = handlerThreadC51368Oro.A00;
                                if (handler2 == null) {
                                    C24750yX.A0O("handler");
                                    throw C0RU.createAndThrow();
                                }
                                AbstractC50863Ofy.A1H(handler2, i);
                                z = false;
                                while (handlerThreadC51368Oro.A01 == null && handlerThreadC51368Oro.A04 == null && handlerThreadC51368Oro.A03 == null) {
                                    try {
                                        handlerThreadC51368Oro.wait();
                                    } catch (InterruptedException e4) {
                                        QSX qsx3 = DummySurface.A02;
                                        if (qsx3 != null && qsx3.A0a() == i) {
                                            AnonymousClass001.A16();
                                            throw AnonymousClass001.A0U(e4);
                                        }
                                        z = true;
                                    }
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                        if (z) {
                            AnonymousClass001.A16();
                        }
                        RuntimeException runtimeException = handlerThreadC51368Oro.A04;
                        Error error = handlerThreadC51368Oro.A03;
                        if (runtimeException != null) {
                            throw runtimeException;
                        }
                        if (error != null) {
                            throw error;
                        }
                        DummySurface dummySurface = handlerThreadC51368Oro.A01;
                        if (dummySurface == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        qri3.A05 = dummySurface;
                        c54578RBn.A00(context, dummySurface, c53734QZx, null, qsx);
                    }
                    C18N.A1M(c54578RBn, qri3.A0D, 0);
                }
            }
            A0F(this, "initializeMediaAccuracyCapturer", new Object[0]);
            if (qRt == null) {
                this.A0C = new RAB();
            }
            C53980QkI c53980QkI = new C53980QkI(context2, null, this.A0C, interfaceC56077RvR, interfaceC55726RnR, interfaceC55877RrW);
            long j = C54094Qom.A0r;
            InterfaceC55724RnP interfaceC55724RnP = this.A0c;
            QZ6 qz65 = this.A0L;
            C53926Qj3 c53926Qj3 = this.A0e;
            QRI qri4 = this.A0H;
            if (qri4 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            InterfaceC55826RqM interfaceC55826RqM2 = this.A0M;
            C54014Qlp c54014Qlp = this.A0b;
            C54094Qom c54094Qom = new C54094Qom(c53917Qif, c54014Qlp, interfaceC55724RnP, interfaceC56077RvR, c53926Qj3, qri4, this.A0k, qz65, interfaceC55826RqM2, c53980QkI);
            this.A11 = c54094Qom;
            if (this.A0R) {
                c54094Qom.A0K = false;
            }
            A0E(this, "initialize mMultipleTrackCoordinatorRealtime.preparePlayer");
            c54094Qom.A0P(this.A0h, this.A0L.A0J);
            if (A0Q()) {
                try {
                    InterfaceC55875RrU interfaceC55875RrU = this.A0j.A08;
                    if (interfaceC55875RrU != null) {
                        String str = this.A0r;
                        if (!AnonymousClass001.A0F(interfaceC55875RrU.ApE(), AbstractC10760Rg.A0k("media_composition_and_media_metadata_spec_wf", str, ".json")).exists()) {
                            C53698QXm.A00(interfaceC55875RrU, str);
                        }
                        if (this.A0L.A09.A01() && (executorService = this.A0O) != null) {
                            executorService.execute(new ROI(this));
                        }
                    } else if (this.A0L.A09.A02()) {
                        A0E(this, AnonymousClass001.A0Z(new Throwable().getStackTrace(), "TempFileProvider is null with stackTrace =", AnonymousClass001.A0k()));
                    }
                } catch (Throwable th4) {
                    A0I(this, th4, false);
                }
            }
            A0J(EnumC52188Pet.A07);
            A0B(new C53542QNh(this, C0RG.A0u, Long.valueOf(l != null ? TimeUnit.MICROSECONDS.convert(l.longValue(), TimeUnit.NANOSECONDS) : c51764P1g.A02(TimeUnit.MICROSECONDS))), false);
            long jA0K = AbstractC50863Ofy.A0K(jCurrentTimeMillis);
            mapA0w.putAll(A02());
            AbstractC44810L6p.A1N("media_player_prepare_time_ms", mapA0w, jA0K);
            if (this.A08 == -1) {
                this.A08 = jA0K;
            }
            C54044Qmv c54044Qmv3 = this.A0L.A0C;
            if (c54044Qmv3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            A0F(this, "logPrepare mMediaComposition=%s, params=%s", c54044Qmv3, mapA0w);
            AbstractC93744aC.A1M(c54044Qmv3, "media_composition", mapA0w);
            mapA0w.put("media_composition_hash", c54044Qmv3.A0A());
            C54014Qlp.A01(c54014Qlp, "media_player_prepare", mapA0w);
        } catch (Throwable th5) {
            long jA0K2 = AbstractC50863Ofy.A0K(jCurrentTimeMillis);
            mapA0w.putAll(A02());
            AbstractC44810L6p.A1N("media_player_prepare_time_ms", mapA0w, jA0K2);
            if (this.A08 == -1) {
                this.A08 = jA0K2;
            }
            C54044Qmv c54044Qmv4 = this.A0L.A0C;
            if (c54044Qmv4 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            A0F(this, "logPrepare mMediaComposition=%s, params=%s", c54044Qmv4, mapA0w);
            C54014Qlp c54014Qlp2 = this.A0b;
            AbstractC93744aC.A1M(c54044Qmv4, "media_composition", mapA0w);
            mapA0w.put("media_composition_hash", c54044Qmv4.A0A());
            C54014Qlp.A01(c54014Qlp2, "media_player_prepare", mapA0w);
            throw th5;
        }
    }

    private final void A0L(Object obj, String str, String str2) {
        ConcurrentHashMap concurrentHashMap;
        C54044Qmv c54044Qmv = this.A0L.A0C;
        if (c54044Qmv == null) {
            throw AnonymousClass001.A0O();
        }
        C55297Rew c55297Rew = C55297Rew.A00;
        C24750yX.A0G(str, 0);
        AbstractC93764aE.A0k(2, str2, obj, c55297Rew);
        C53906QiN c53906QiNA09 = c54044Qmv.A09(PfR.A05, str);
        if (c53906QiNA09 != null) {
            MediaEffect mediaEffect = c53906QiNA09.A01;
            if (mediaEffect instanceof P6Q) {
                C24750yX.A0K(mediaEffect, "null cannot be cast to non-null type com.facebook.videolite.transcoder.base.composition.IgluMediaEffect");
                P6Q p6q = (P6Q) mediaEffect;
                if (obj instanceof Float) {
                    p6q.A00.A04(str2, (Float) obj);
                } else if (obj instanceof Boolean) {
                    p6q.A00.A03(str2, (Boolean) obj);
                } else if (obj instanceof Integer) {
                    p6q.A00.A05(str2, (Integer) obj);
                } else {
                    if (obj instanceof String) {
                        concurrentHashMap = p6q.A00.A00().A08;
                    } else if (obj instanceof float[]) {
                        p6q.A00.A07(str2, (float[]) obj);
                    } else {
                        if (!(obj instanceof ValueMapFilterModel)) {
                            if (obj instanceof List) {
                                Iterable iterable = (Iterable) obj;
                                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                                    Iterator it = iterable.iterator();
                                    while (it.hasNext()) {
                                        if (!(it.next() instanceof float[])) {
                                        }
                                    }
                                }
                                concurrentHashMap = p6q.A00.A00().A07;
                            }
                            c55297Rew.invoke();
                            throw null;
                        }
                        ValueMapFilterModel valueMapFilterModel = (ValueMapFilterModel) obj;
                        C24750yX.A0G(valueMapFilterModel, 1);
                        p6q.A00.A02(valueMapFilterModel.A01(), str2);
                    }
                    if (obj == null) {
                        concurrentHashMap.remove(str2);
                    } else {
                        concurrentHashMap.put(str2, obj);
                    }
                }
                A0C(this);
                return;
            }
        }
        throw AbstractC10760Rg.A04("doUpdateIgluEffectParameter: no IgluMediaEffect found with id ", str);
    }

    public static final void A0M(String str, Throwable th) {
        Object[] objArr;
        String str2;
        while (th != null && th != th.getCause()) {
            if (th instanceof MediaCodec.CodecException) {
                MediaCodec.CodecException codecException = (MediaCodec.CodecException) th;
                objArr = new Object[]{str, codecException.getMessage(), codecException.getDiagnosticInfo(), Boolean.valueOf(codecException.isRecoverable()), Boolean.valueOf(codecException.isTransient())};
                str2 = "%s::%s::diagnosticInfo=%s::isRecoverable=%s::isTransient=%s";
            } else {
                objArr = new Object[]{str, th.getMessage()};
                str2 = "%s::%s";
            }
            C18960nH.A0K("FBMediaCompositionPlayer", str2, th, objArr);
            th = th.getCause();
        }
    }

    private final void A0N(Map map) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.putAll(A02());
        mapA0w.putAll(this.A0t);
        if (!map.isEmpty()) {
            mapA0w.putAll(map);
        }
        C54014Qlp c54014Qlp = this.A0b;
        HashMap mapA0w2 = AnonymousClass001.A0w();
        mapA0w2.putAll(mapA0w);
        mapA0w2.put("seek_stats", C54014Qlp.A00(mapA0w2));
        C54014Qlp.A01(c54014Qlp, C18M.A00(1536), mapA0w2);
    }

    private final void A0O(boolean z) {
        A0F(this, "doPause: isUserTriggeredPause=%s", Boolean.valueOf(z));
        if (A0R()) {
            EnumC52188Pet enumC52188Pet = this.A12;
            EnumC52188Pet enumC52188Pet2 = EnumC52188Pet.A03;
            if (enumC52188Pet != enumC52188Pet2) {
                C53904QiK c53904QiK = this.A0k;
                if (c53904QiK != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (c53904QiK.A0M.compareAndSet(true, false)) {
                        C53904QiK.A01(c53904QiK, -13L);
                        long j = c53904QiK.A06;
                        if (j > 0) {
                            c53904QiK.A0B += jCurrentTimeMillis - j;
                            C53904QiK.A02(c53904QiK, null, jCurrentTimeMillis);
                        }
                    }
                }
                C54094Qom c54094Qom = this.A11;
                if (c54094Qom == null) {
                    throw AnonymousClass001.A0O();
                }
                C54094Qom.A0F("pausePlayback", new Object[0]);
                C54094Qom.A0B(c54094Qom, c54094Qom.A0p);
                C54033Qme c54033Qme = c54094Qom.A0E;
                if (c54033Qme != null) {
                    AbstractC50863Ofy.A1H(c54033Qme.A0D, 6);
                }
                A0F(this, "onPlaybackStopped", new Object[0]);
                this.A0A = 0L;
                if (c53904QiK != null) {
                    c53904QiK.A06 = -1L;
                    C53904QiK.A01(c53904QiK, -14L);
                }
                A0J(enumC52188Pet2);
                if (z) {
                    C54014Qlp.A01(this.A0b, C18M.A00(1535), A02());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A0P(boolean z) {
        boolean z2;
        boolean z3;
        long jA04;
        if (this.A12 == EnumC52188Pet.A05) {
            C51764P1g c51764P1g = this.A0F;
            if (c51764P1g == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C54094Qom c54094Qom = this.A11;
            if (c54094Qom == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            TimeUnit timeUnit = TimeUnit.MICROSECONDS;
            long jA01 = c51764P1g.A01(timeUnit);
            long jA00 = C54094Qom.A00(c54094Qom, this.A0A, jA01, -1L, false, z);
            AbstractC52795PtV abstractC52795PtV = this.A0E;
            if (abstractC52795PtV != null) {
                abstractC52795PtV.A00(PfR.A04, Long.valueOf(c54094Qom.A0K()), c54094Qom.A0o == 0 ? 0.0f : (float) Math.min(c54094Qom.A0p / c54094Qom.A0o, 1.0d));
            }
            if (c51764P1g.A05(timeUnit, jA00, this.A0L.A0E.A2H())) {
                z2 = jA00 == jA01;
            }
            Pf0 pf0 = Pf0.A03;
            A09(pf0);
            if (!z2) {
                z3 = false;
                jA04 = c54094Qom.A0J ? this.A0L.A0E.A04() : 0;
            } else {
                if (!this.A13) {
                    A0E(this, "doWork setPlaybackState PLAYBACK_COMPLETE");
                    A0J(EnumC52188Pet.A04);
                    return;
                }
                C53904QiK c53904QiK = this.A0k;
                if (c53904QiK != null) {
                    c53904QiK.A04 = System.currentTimeMillis();
                    c53904QiK.A06 = -1L;
                    C53904QiK.A01(c53904QiK, -16L);
                }
                A0B(new C53542QNh(this, C0RG.A15, Long.valueOf(c51764P1g.A02(timeUnit))), false);
                this.A0A = System.currentTimeMillis();
                if (c53904QiK != null) {
                    c53904QiK.A05 = System.currentTimeMillis();
                }
                z3 = true;
                jA04 = 10;
            }
            A0A(pf0, z3, jA04);
        }
    }

    private final boolean A0Q() {
        return this.A0L.A09.A0D() || this.A0L.A09.A08();
    }

    private final boolean A0R() {
        return this.A12 == EnumC52188Pet.A07 || this.A12 == EnumC52188Pet.A05 || this.A12 == EnumC52188Pet.A03 || this.A12 == EnumC52188Pet.A09 || this.A12 == EnumC52188Pet.A04;
    }

    public static final boolean A0S(RBW rbw) {
        QZ6 qz6 = rbw.A0L;
        C53734QZx c53734QZx = qz6.A0A;
        return c53734QZx != null && c53734QZx.A09 == 7 && qz6.A0E.A1l() && rbw.A0L.A0E.A0c();
    }

    @Override // p000X.InterfaceC44622Kzg
    public void AOR() {
        this.A0R = true;
    }

    @Override // p000X.InterfaceC44622Kzg
    public long Ahq() {
        C54094Qom c54094Qom = this.A11;
        if (c54094Qom != null) {
            return c54094Qom.A0K() * 1000;
        }
        return 0L;
    }

    @Override // p000X.InterfaceC44622Kzg
    public long Akq() {
        if (this.A11 == null) {
            return 0L;
        }
        C54094Qom c54094Qom = this.A11;
        if (c54094Qom != null) {
            return c54094Qom.A0o * 1000;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC44622Kzg
    public void ChI() {
        A0F(this, "play", C18N.A1Z());
        C53904QiK c53904QiK = this.A0k;
        if (c53904QiK != null) {
            c53904QiK.A04 = System.currentTimeMillis();
            C53904QiK.A01(c53904QiK, -2L);
        }
        A0A(Pf0.A05, null, 0L);
    }

    @Override // p000X.InterfaceC44622Kzg
    public void CiR() {
        Cid(0L);
    }

    @Override // p000X.InterfaceC44622Kzg
    public void Cid(long j) {
        Long lValueOf = Long.valueOf(j);
        A0F(this, "prepareAndSeek: seekToPositionNs=%s", lValueOf);
        if (this.A0L.A0C != null) {
            A0A(Pf0.A06, lValueOf, 0L);
        }
    }

    @Override // p000X.InterfaceC44622Kzg
    public void CuY(long j) {
        C53542QNh c53542QNh = new C53542QNh(this, C0RG.A00, Long.valueOf(TimeUnit.NANOSECONDS.toMicros(j)));
        A0F(this, "seekTo: %s", c53542QNh);
        Pf0 pf0 = Pf0.A0A;
        A09(pf0);
        C54094Qom c54094Qom = this.A11;
        if (c54094Qom != null) {
            Long l = c53542QNh.A02.A11 == null ? null : c53542QNh.A01;
            C54094Qom.A0F("interruptSeek", new Object[0]);
            C52885Pv7 c52885Pv7 = c54094Qom.A0W;
            P1B p1b = c52885Pv7.A09;
            p1b.A06 = true;
            p1b.A04 = l;
            if (c52885Pv7.A03() || (p1b.A05 && !p1b.A07 && c52885Pv7.A0D)) {
                C53752QaJ c53752QaJ = c54094Qom.A0T;
                AbstractC53801QbX.A02("DemuxDecodeWrapperManager", "interruptSeek", new Object[0]);
                Iterator<E> it = PfR.A00.iterator();
                while (it.hasNext()) {
                    AbstractMap abstractMapA10 = AbstractC50863Ofy.A10(it.next(), c53752QaJ.A01);
                    if (abstractMapA10 != null) {
                        Iterator itA11 = AnonymousClass001.A11(abstractMapA10);
                        while (itA11.hasNext()) {
                            ((InterfaceC56028RuZ) C18N.A0o(itA11)).BUU();
                        }
                    }
                }
            }
        }
        A0A(pf0, c53542QNh, 0L);
    }

    @Override // p000X.InterfaceC44622Kzg
    public void CvX(InterfaceC55820RqG interfaceC55820RqG, InterfaceC55821RqH interfaceC55821RqH, String str) {
        C24750yX.A0G(interfaceC55820RqG, 0);
        if (A0R() && this.A0L.A0E.A1B()) {
            A07(interfaceC55820RqG, interfaceC55821RqH, str);
        } else {
            A0A(Pf0.A0B, new Object[]{interfaceC55820RqG, interfaceC55821RqH, str}, 0L);
        }
    }

    @Override // p000X.InterfaceC44622Kzg
    public void CyI(String str) {
        this.A0N = str;
    }

    @Override // p000X.InterfaceC44622Kzg
    public void D2r(C51764P1g c51764P1g) {
        A0F(this, "setPlayTimeRange: timeRange=%s", c51764P1g);
        C54014Qlp c54014Qlp = this.A0b;
        HashMap mapA02 = A02();
        AbstractC93744aC.A1M(c51764P1g, "time_range", mapA02);
        C54014Qlp.A01(c54014Qlp, "media_player_set_time_range", mapA02);
        Pf0 pf0 = Pf0.A0D;
        A09(pf0);
        A09(Pf0.A0A);
        A0A(pf0, c51764P1g, 0L);
    }

    @Override // p000X.InterfaceC44622Kzg
    public void D2t(InterfaceC55732RnX interfaceC55732RnX) {
        this.A0p.post(new RS0(this, interfaceC55732RnX));
    }

    @Override // p000X.InterfaceC44622Kzg
    public void D2x(InterfaceC55733RnY interfaceC55733RnY, long j) {
        this.A09 = j;
        this.A0p.post(new RU7(this, interfaceC55733RnY, j));
    }

    @Override // p000X.InterfaceC44622Kzg
    public void D31(InterfaceC55734RnZ interfaceC55734RnZ) {
        this.A0p.post(new RS1(this, interfaceC55734RnZ));
    }

    @Override // p000X.InterfaceC44622Kzg
    public void D4e(boolean z) {
        C54014Qlp c54014Qlp = this.A0b;
        HashMap mapA02 = A02();
        AbstractC44810L6p.A1O("loop", mapA02, z);
        C54014Qlp.A01(c54014Qlp, C18M.A00(1537), mapA02);
        this.A13 = z;
    }

    @Override // p000X.InterfaceC44622Kzg
    public void DEl(InterfaceC55916RsK interfaceC55916RsK, File file, int i, int i2) {
        IllegalStateException illegalStateExceptionA0P;
        A0F(this, "takeSnapshot", new Object[0]);
        if (!A0R()) {
            A0F(this, "takeSnapshot: Player is in inactive state=%s", this.A12);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Player is in inactive state: ");
            sbA0k.append(this.A12);
            illegalStateExceptionA0P = AbstractC50864Ofz.A0q(sbA0k);
        } else {
            if (this.A0H != null) {
                A0E(this, "mMultipleOutputCoordinatorRealtime.takeSnapshot");
                QRI qri = this.A0H;
                if (qri == null) {
                    throw AnonymousClass001.A0O();
                }
                RAL ral = new RAL(interfaceC55916RsK, this);
                Object objA0h = AbstractC93744aC.A0h(qri.A0D, 0);
                if (objA0h == null) {
                    throw AnonymousClass001.A0O();
                }
                InterfaceC56024RuU interfaceC56024RuU = ((C54578RBn) objA0h).A00;
                if (interfaceC56024RuU == null) {
                    throw AnonymousClass001.A0O();
                }
                interfaceC56024RuU.DEk(ral, file, i, i2);
                return;
            }
            A0E(this, "takeSnapshot: VideoEncoder is null");
            illegalStateExceptionA0P = AnonymousClass001.A0P("VideoEncoder is null");
        }
        interfaceC55916RsK.C3K(illegalStateExceptionA0P);
    }

    @Override // p000X.InterfaceC44622Kzg
    public boolean DHy(PfR pfR, MediaEffect mediaEffect, String str) {
        C24750yX.A0H(pfR, 0, str);
        A0F(this, "updateEffect: newEffect=%s, effectId=%s", mediaEffect.toString(), str);
        C54044Qmv c54044Qmv = this.A0L.A0C;
        if (c54044Qmv == null) {
            throw AnonymousClass001.A0O();
        }
        if (!C54044Qmv.A04(pfR, str, c54044Qmv.A01, c54044Qmv.A03)) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ConcurrentHashMap concurrentHashMap = this.A0u;
        Object objRemove = concurrentHashMap.remove(str);
        if (objRemove != null) {
            this.A0p.A01(objRemove);
        }
        Object[] objArr = {pfR, null, mediaEffect, str, Long.valueOf(jCurrentTimeMillis)};
        concurrentHashMap.put(str, objArr);
        A0A(Pf0.A0L, objArr, 0L);
        return true;
    }

    @Override // p000X.InterfaceC44622Kzg
    public boolean DI9(boolean z) {
        QRI qri = this.A0H;
        if (qri == null) {
            return false;
        }
        this.A0p.post(new RU9(this, qri, z));
        return z && A0S(this);
    }

    @Override // p000X.InterfaceC44622Kzg
    public boolean DIE(String str, Map map) {
        C54044Qmv c54044Qmv = this.A0L.A0C;
        if (c54044Qmv == null) {
            throw AnonymousClass001.A0O();
        }
        if (!C54044Qmv.A04(PfR.A05, str, c54044Qmv.A01, c54044Qmv.A03)) {
            return false;
        }
        Pf0 pf0 = Pf0.A0J;
        A09(pf0);
        A0A(pf0, new Object[]{str, map}, 0L);
        return true;
    }

    @Override // p000X.InterfaceC44622Kzg
    public void DIS(C54044Qmv c54044Qmv) {
        DIT(c54044Qmv, this.A0L.A0E.A19() ? -1L : Ahq());
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0070  */
    @Override // p000X.InterfaceC44622Kzg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DIT(C54044Qmv c54044Qmv, long j) {
        float f;
        C54044Qmv c54044Qmv2;
        boolean z;
        boolean zA1D;
        C54044Qmv c54044Qmv3;
        ExecutorService executorService;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = c54044Qmv.toString();
        Long lValueOf = Long.valueOf(j);
        A0F(this, "updateMediaComposition: mediaComposition=%s, seekToPositionNs=%s", string, lValueOf);
        A0F(this, "updateAudioVolume: mediaComposition=%s", c54044Qmv.toString());
        PfR pfR = PfR.A02;
        List listA14 = AbstractC50863Ofy.A14(pfR, c54044Qmv.A00);
        if (listA14 == null || listA14.isEmpty()) {
            f = 0.0f;
        } else {
            if (listA14.size() <= 1) {
                MediaEffect mediaEffect = ((C53906QiN) listA14.get(0)).A01;
                if (mediaEffect instanceof P6T) {
                    f = ((P6T) mediaEffect).A00;
                }
                A0F(this, "updateSegmentNumbers: mediaComposition=%s", c54044Qmv.toString());
                HashMap mapA0E = c54044Qmv.A0E(PfR.A05);
                this.A05 = mapA0E == null ? mapA0E.size() : 0;
                HashMap mapA0E2 = c54044Qmv.A0E(pfR);
                this.A02 = mapA0E2 == null ? mapA0E2.size() : 0;
                HashMap mapA0E3 = c54044Qmv.A0E(PfR.A04);
                this.A04 = mapA0E3 == null ? mapA0E3.size() : 0;
                c54044Qmv2 = this.A0L.A0C;
                z = false;
                if (c54044Qmv2 != null && Q8O.A00(c54044Qmv2, c54044Qmv) && (!C24750yX.areEqual(c54044Qmv2.A0C(pfR), c54044Qmv.A0C(pfR)))) {
                    z = true;
                }
                A0F(this, "updateMediaComposition: mediaCompositionDeltaUtil.isOnlyAudioEffectChanged=%s", Boolean.valueOf(z));
                QZ6 qz6 = this.A0L;
                zA1D = qz6.A0E.A1D();
                boolean zA00 = Q8P.A00(qz6.A0C, c54044Qmv);
                if (zA1D || !zA00) {
                    c54044Qmv3 = this.A0L.A0C;
                    if (c54044Qmv3 != null || !Q8O.A00(c54044Qmv3, c54044Qmv) || !(!C24750yX.areEqual(c54044Qmv3.A0C(pfR), c54044Qmv.A0C(pfR)))) {
                        Pf0 pf0 = Pf0.A0K;
                        A09(pf0);
                        A0A(pf0, new Object[]{c54044Qmv, lValueOf, Long.valueOf(jCurrentTimeMillis)}, 0L);
                        if (A0Q() || !this.A0L.A09.A01() || (executorService = this.A0O) == null) {
                            return;
                        }
                        executorService.execute(new ROK(this));
                        return;
                    }
                    A0F(this, "logUpdateAudioEffects: mediaComposition=%s, getCurPlaybackStatusParams=%s", c54044Qmv.toString(), A02());
                    C54014Qlp c54014Qlp = this.A0b;
                    HashMap mapA02 = A02();
                    AbstractC93744aC.A1M(c54044Qmv, "media_composition", mapA02);
                    mapA02.put("media_composition_hash", c54044Qmv.A0A());
                    C54014Qlp.A01(c54014Qlp, "media_player_update_audio_effects", mapA02);
                    Pf0 pf02 = Pf0.A0G;
                    A09(pf02);
                    A0A(pf02, AbstractC50863Ofy.A1Z(c54044Qmv, jCurrentTimeMillis), 0L);
                    return;
                }
                return;
            }
            f = 1.0f;
        }
        this.A00 = f;
        A0F(this, "updateSegmentNumbers: mediaComposition=%s", c54044Qmv.toString());
        HashMap mapA0E4 = c54044Qmv.A0E(PfR.A05);
        this.A05 = mapA0E4 == null ? mapA0E4.size() : 0;
        HashMap mapA0E22 = c54044Qmv.A0E(pfR);
        this.A02 = mapA0E22 == null ? mapA0E22.size() : 0;
        HashMap mapA0E32 = c54044Qmv.A0E(PfR.A04);
        this.A04 = mapA0E32 == null ? mapA0E32.size() : 0;
        c54044Qmv2 = this.A0L.A0C;
        z = false;
        if (c54044Qmv2 != null) {
            z = true;
        }
        A0F(this, "updateMediaComposition: mediaCompositionDeltaUtil.isOnlyAudioEffectChanged=%s", Boolean.valueOf(z));
        QZ6 qz62 = this.A0L;
        zA1D = qz62.A0E.A1D();
        boolean zA002 = Q8P.A00(qz62.A0C, c54044Qmv);
        if (zA1D) {
        }
        c54044Qmv3 = this.A0L.A0C;
        if (c54044Qmv3 != null) {
        }
        Pf0 pf03 = Pf0.A0K;
        A09(pf03);
        A0A(pf03, new Object[]{c54044Qmv, lValueOf, Long.valueOf(jCurrentTimeMillis)}, 0L);
        if (A0Q()) {
        }
    }

    @Override // p000X.InterfaceC44622Kzg
    public void DIn(Surface surface) {
        A0F(this, "updatePlayerSurface", C18N.A1Z());
        A0A(Pf0.A0M, new Object[]{surface}, 0L);
    }

    @Override // p000X.InterfaceC44622Kzg
    public void DJb(C51764P1g c51764P1g, String str) {
        A0F(this, "updateTrim", C18N.A1Z());
        A0A(Pf0.A0N, new Comparable[]{str, c51764P1g}, 0L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:1253:?, code lost:
    
        throw p000X.AnonymousClass001.A0P("Required value was null.");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:852:0x0569 A[Catch: all -> 0x0f5b, TryCatch #3 {all -> 0x0f5b, blocks: (B:651:0x0026, B:652:0x002e, B:653:0x0031, B:654:0x0038, B:1139:0x0d60, B:1141:0x0d98, B:1143:0x0db1, B:1144:0x0db8, B:1145:0x0dbb, B:1152:0x0e15, B:657:0x003d, B:1146:0x0dc3, B:1148:0x0dfb, B:1150:0x0e07, B:1151:0x0e0e, B:660:0x0046, B:1154:0x0e19, B:1156:0x0e20, B:1157:0x0e22, B:1159:0x0e27, B:1160:0x0e2a, B:663:0x004f, B:665:0x0056, B:667:0x007e, B:669:0x0082, B:671:0x008d, B:673:0x009e, B:675:0x00a6, B:676:0x00ac, B:678:0x00b2, B:682:0x00cd, B:683:0x00d3, B:684:0x00d9, B:687:0x0103, B:689:0x010b, B:691:0x012d, B:692:0x0136, B:694:0x013c, B:696:0x0142, B:699:0x0159, B:700:0x015d, B:702:0x0163, B:704:0x0179, B:706:0x0181, B:708:0x018d, B:709:0x0198, B:711:0x01a2, B:715:0x01c5, B:717:0x01d1, B:719:0x01d9, B:721:0x01eb, B:712:0x01ae, B:714:0x01b4, B:720:0x01e5, B:1163:0x0e3a, B:1165:0x0e42, B:1166:0x0e45, B:1168:0x0e5d, B:1174:0x0e6e, B:1175:0x0e80, B:1169:0x0e61, B:1171:0x0e65, B:1172:0x0e68, B:722:0x01f1, B:723:0x01f7, B:724:0x01fd, B:726:0x0205, B:728:0x020d, B:729:0x0217, B:731:0x021d, B:733:0x022d, B:735:0x0233, B:736:0x0252, B:737:0x0255, B:738:0x025e, B:740:0x026f, B:741:0x0285, B:742:0x028b, B:743:0x0291, B:744:0x0297, B:745:0x029f, B:746:0x02a5, B:748:0x02ad, B:788:0x039b, B:854:0x057e, B:753:0x02fc, B:755:0x0306, B:757:0x0310, B:759:0x0316, B:761:0x032e, B:763:0x0337, B:765:0x0345, B:767:0x034b, B:769:0x0351, B:770:0x0355, B:772:0x035f, B:773:0x0363, B:775:0x0369, B:778:0x0377, B:780:0x037b, B:782:0x037f, B:783:0x0389, B:785:0x038d, B:787:0x0391, B:789:0x03a7, B:790:0x03ad, B:791:0x03b3, B:793:0x03bb, B:795:0x03e3, B:797:0x03eb, B:850:0x0561, B:852:0x0569, B:853:0x057b, B:798:0x03f4, B:799:0x03fa, B:845:0x0535, B:847:0x0552, B:849:0x055a, B:855:0x0583, B:802:0x0404, B:804:0x040c, B:806:0x0432, B:808:0x043a, B:809:0x043e, B:811:0x0444, B:813:0x045a, B:815:0x0461, B:816:0x0478, B:841:0x0511, B:843:0x051e, B:844:0x0530, B:817:0x0479, B:819:0x047d, B:821:0x0484, B:822:0x049b, B:823:0x049c, B:825:0x04a0, B:827:0x04a7, B:828:0x04c2, B:829:0x04c3, B:831:0x04c7, B:833:0x04ce, B:834:0x04e9, B:835:0x04ea, B:837:0x04ee, B:839:0x04f5, B:840:0x0510, B:1177:0x0e9c, B:1179:0x0ea0, B:1180:0x0ebb, B:1181:0x0ebc, B:1182:0x0ec2, B:856:0x0589, B:857:0x058f, B:859:0x0597, B:860:0x059d, B:1184:0x0ec4, B:1185:0x0ee3, B:1187:0x0ee9, B:863:0x05a7, B:1188:0x0ef9, B:1190:0x0eff, B:1191:0x0f11, B:1193:0x0f17, B:1195:0x0f1f, B:866:0x05b1, B:868:0x05b9, B:870:0x05d7, B:872:0x05f2, B:873:0x05f6, B:875:0x05fc, B:1196:0x0f23, B:1198:0x0f27, B:1199:0x0f2c, B:876:0x0606, B:877:0x060c, B:1201:0x0f2f, B:880:0x0616, B:881:0x061c, B:1067:0x0b2d, B:1069:0x0b46, B:1071:0x0b4a, B:1072:0x0b4f, B:1077:0x0b5b, B:1079:0x0b74, B:1081:0x0b78, B:1082:0x0b7d, B:1083:0x0b82, B:1084:0x0b83, B:1086:0x0b90, B:1088:0x0b97, B:1119:0x0c62, B:1089:0x0baa, B:1138:0x0d5f, B:1090:0x0bb0, B:1093:0x0bb6, B:1095:0x0bbc, B:1096:0x0bc2, B:1098:0x0bc8, B:1101:0x0bd7, B:1103:0x0bdf, B:1105:0x0be7, B:1107:0x0bfe, B:1108:0x0c02, B:1110:0x0c0a, B:1111:0x0c17, B:1116:0x0c33, B:1118:0x0c4e, B:1121:0x0c66, B:1112:0x0c29, B:1122:0x0cb2, B:1124:0x0cba, B:1128:0x0cee, B:1133:0x0d24, B:1137:0x0d43, B:1135:0x0d3d, B:1129:0x0cf2, B:1131:0x0d1b, B:1132:0x0d1f, B:882:0x062d, B:884:0x0634, B:885:0x063a, B:890:0x064b, B:891:0x0651, B:895:0x065f, B:896:0x0665, B:900:0x0673, B:901:0x0675, B:905:0x0683, B:906:0x0689, B:908:0x06a7, B:910:0x06b5, B:911:0x06b7, B:913:0x06c4, B:914:0x06c6, B:916:0x06d3, B:917:0x06d5, B:919:0x06e2, B:920:0x06e4, B:922:0x06fb, B:924:0x0716, B:925:0x071c, B:926:0x0722, B:927:0x0728, B:923:0x0701, B:931:0x0733, B:933:0x0737, B:934:0x073d, B:938:0x074c, B:940:0x0750, B:941:0x0756, B:945:0x0765, B:947:0x0769, B:949:0x0771, B:950:0x0777, B:951:0x077b, B:956:0x078e, B:958:0x0792, B:960:0x079a, B:961:0x07a0, B:962:0x07a4, B:965:0x07b4, B:966:0x07d7, B:968:0x07e4, B:970:0x07ee, B:971:0x07fa, B:973:0x07fe, B:974:0x0802, B:976:0x0806, B:977:0x080a, B:979:0x0819, B:980:0x081d, B:982:0x0821, B:983:0x0828, B:991:0x0845, B:993:0x084b, B:994:0x084f, B:996:0x085c, B:997:0x0864, B:999:0x0875, B:1002:0x0883, B:1003:0x0885, B:990:0x0840, B:1004:0x098a, B:1006:0x0990, B:1008:0x099d, B:1010:0x09a7, B:1011:0x09b3, B:1013:0x09b7, B:1014:0x09bb, B:1016:0x09c4, B:1017:0x09c8, B:1019:0x09cc, B:1020:0x09d0, B:1027:0x09e8, B:1029:0x09ee, B:1030:0x09f2, B:1032:0x0a07, B:1034:0x0a11, B:1035:0x0a13, B:1036:0x0a3e, B:1038:0x0a4b, B:1040:0x0a4f, B:1042:0x0a53, B:1043:0x0a5f, B:1044:0x0a63, B:1046:0x0a7d, B:1048:0x0a87, B:1049:0x0a8a, B:1051:0x0a93, B:1053:0x0a9d, B:1059:0x0ab6, B:1061:0x0aba, B:1058:0x0aaf, B:1062:0x0ae8, B:1064:0x0b05, B:1066:0x0b0e, B:1055:0x0aa4, B:1074:0x0b55, B:1075:0x0b59, B:1056:0x0aaa), top: B:1218:0x0026, inners: #0, #2 }] */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean handleMessage(Message message) {
        String strValueOf;
        EnumEntries enumEntries;
        Object obj;
        C53542QNh c53542QNh;
        ScheduledFuture scheduledFuture;
        Long lValueOf;
        Long lValueOf2;
        Integer numValueOf;
        C54033Qme c54033Qme;
        AHU ahuB9Y;
        Collection collectionValues;
        AHU ahuB9Y2;
        Collection collectionValues2;
        C52719PsB c52719PsB;
        C52719PsB c52719PsB2;
        C52719PsB c52719PsB3;
        C52719PsB c52719PsB4;
        MediaEffect mediaEffect;
        AbstractC53766Qae abstractC53766Qae;
        Map map;
        Object obj2;
        long jA00;
        C51764P1g c51764P1g;
        Map map2;
        Object obj3;
        C53778Qax c53778QaxA08;
        int iA0K;
        C53585QPt c53585QPt;
        C24750yX.A0G(message, 0);
        int i = message.what;
        Pf0 pf0 = null;
        if (i >= 0) {
            try {
                enumEntries = Pf0.A00;
            } catch (Throwable th) {
                th = th;
            }
            if (i < enumEntries.size()) {
                Pf0 pf02 = (Pf0) enumEntries.get(i);
                try {
                    obj = message.obj;
                } catch (Throwable th2) {
                    th = th2;
                    pf0 = pf02;
                    A0F(this, "handleMessage: onPlaybackException=%s", th);
                    if (pf0 == null || (strValueOf = pf0.name()) == null) {
                        strValueOf = String.valueOf(i);
                    }
                    A0M(strValueOf, th);
                    A0H(this, th);
                    return false;
                }
                switch (pf02.ordinal()) {
                    case 1:
                        A05();
                        return false;
                    case 2:
                        A0F(this, "doRelease", new Object[0]);
                        HashMap mapA0w = AnonymousClass001.A0w();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        try {
                            Map map3 = this.A0t;
                            C53904QiK c53904QiK = this.A0k;
                            map3.put("overall_playback_time_ms", String.valueOf(c53904QiK != null ? Long.valueOf(c53904QiK.A0B) : null));
                            map3.put("overall_stuck_time_ms", String.valueOf(c53904QiK != null ? Long.valueOf(c53904QiK.A0A) : null));
                            map3.put("overall_rendered_frames", String.valueOf(c53904QiK != null ? Long.valueOf(c53904QiK.A09) : null));
                            map3.put("stuck_times_list", String.valueOf(c53904QiK != null ? c53904QiK.A0L : null));
                            map3.put("stuck_frames_count", String.valueOf(c53904QiK != null ? Long.valueOf(c53904QiK.A0C) : null));
                            map3.put("device_thermal_status", String.valueOf((Object) null));
                            Long lValueOf3 = null;
                            map3.put("device_battery_level", String.valueOf((Object) null));
                            if (c53904QiK != null) {
                                LinkedHashMap linkedHashMapA10 = C18N.A10();
                                Long lValueOf4 = Long.valueOf(c53904QiK.A02);
                                SerialDescriptor serialDescriptor = AbstractC51127Okb.A00;
                                linkedHashMapA10.put("large_stuck_frame_count", lValueOf4 == null ? JsonNull.A00 : new JsonLiteral(lValueOf4, false));
                                Long lValueOf5 = Long.valueOf(c53904QiK.A08);
                                linkedHashMapA10.put("large_stuck_frame_time_ms", lValueOf5 == null ? JsonNull.A00 : new JsonLiteral(lValueOf5, false));
                                Long lValueOf6 = Long.valueOf(c53904QiK.A00);
                                linkedHashMapA10.put("extra_large_stuck_frame_count", lValueOf6 == null ? JsonNull.A00 : new JsonLiteral(lValueOf6, false));
                                Long lValueOf7 = Long.valueOf(c53904QiK.A07);
                                linkedHashMapA10.put("extra_large_stuck_frame_time_ms", lValueOf7 == null ? JsonNull.A00 : new JsonLiteral(lValueOf7, false));
                                map3.put("stuck_frame_stats", new JsonObject(linkedHashMapA10).toString());
                                C52719PsB c52719PsB5 = c53904QiK.A0I;
                                if (c52719PsB5 != null) {
                                    lValueOf3 = Long.valueOf(c52719PsB5.A05);
                                }
                            }
                            map3.put("overall_track_switch_stuck_time_ms", String.valueOf(lValueOf3));
                            map3.put("custom_fps", String.valueOf(this.A01));
                            map3.put("track_switch_stuck_count", String.valueOf((c53904QiK == null || (c52719PsB4 = c53904QiK.A0I) == null) ? null : Long.valueOf(c52719PsB4.A08)));
                            map3.put("track_switch_count", String.valueOf((c53904QiK == null || (c52719PsB3 = c53904QiK.A0I) == null) ? null : Long.valueOf(c52719PsB3.A07)));
                            if (c53904QiK == null || (c52719PsB2 = c53904QiK.A0I) == null) {
                                lValueOf = null;
                            } else {
                                long j = c52719PsB2.A07;
                                lValueOf = Long.valueOf(j > 0 ? (c52719PsB2.A03 + c52719PsB2.A01) / j : -1L);
                            }
                            map3.put("track_switch_between_render_avg", String.valueOf(lValueOf));
                            if (c53904QiK == null || (c52719PsB = c53904QiK.A0I) == null) {
                                lValueOf2 = null;
                            } else {
                                long j2 = c52719PsB.A07;
                                lValueOf2 = Long.valueOf(j2 > 0 ? (c52719PsB.A04 + c52719PsB.A02) / j2 : -1L);
                            }
                            map3.put("track_switch_between_render_max_avg", String.valueOf(lValueOf2));
                            map3.put("debug_rendering_statistics", String.valueOf(c53904QiK != null ? AbstractC10760Rg.A0Z(AbstractC10760Rg.A0M(AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", c53904QiK.A0F, null, -1), ';'), AbstractC12100Xa.A0b("|", "", "", c53904QiK.A0H, null, -1)) : null));
                            C54094Qom c54094Qom = this.A11;
                            if (c54094Qom != null) {
                                long j3 = c54094Qom.A0e.get() > 0 ? c54094Qom.A0g.get() / r2.get() : 0L;
                                int i2 = c54094Qom.A00;
                                long j4 = i2 > 0 ? c54094Qom.A08 / i2 : 0L;
                                int i3 = c54094Qom.A03;
                                long j5 = i3 > 0 ? c54094Qom.A0C / i3 : 0L;
                                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                                int millis = (int) timeUnit.toMillis(j5);
                                int i4 = c54094Qom.A01;
                                long j6 = i4 > 0 ? c54094Qom.A09 / i4 : 0L;
                                int i5 = c54094Qom.A02;
                                long j7 = i5 > 0 ? c54094Qom.A0B / i5 : 0L;
                                Map mapA12 = C18N.A12(PfR.A05, c54094Qom.A0c);
                                C54063QnV.A00((mapA12 == null || (collectionValues2 = mapA12.values()) == null) ? AnonymousClass001.A0t() : AnonymousClass001.A0v(collectionValues2));
                                C53752QaJ c53752QaJ = c54094Qom.A0T;
                                int i6 = c53752QaJ.A02.get();
                                long j8 = i6 > 0 ? c53752QaJ.A03.get() / i6 : 0L;
                                C207489t1 c207489t1 = new C207489t1();
                                c207489t1.A02 = -1L;
                                c207489t1.A01 = -1L;
                                c207489t1.A00 = -1L;
                                C54033Qme c54033Qme2 = c54094Qom.A0E;
                                if (c54033Qme2 != null && (ahuB9Y2 = c54033Qme2.A0F.A02.B9Y()) != null) {
                                    c207489t1 = ahuB9Y2.A0E;
                                }
                                long j9 = c54094Qom.A0A;
                                int i7 = (int) j8;
                                int millis2 = (int) timeUnit.toMillis(j3);
                                int i8 = (int) j4;
                                int millis3 = (int) timeUnit.toMillis(c54094Qom.A0f.get());
                                int millis4 = (int) timeUnit.toMillis(j6);
                                int millis5 = (int) timeUnit.toMillis(j7);
                                C52885Pv7 c52885Pv7 = c54094Qom.A0W;
                                P1J p1jA01 = c52885Pv7.A01();
                                P14 p14 = c52885Pv7.A0B;
                                int i9 = p1jA01.A04;
                                P1K p1k = (P1K) p1jA01.A00;
                                int i10 = p1jA01.A03;
                                int i11 = p1jA01.A02;
                                int i12 = p1jA01.A05;
                                int i13 = p1jA01.A01;
                                P1K p1k2 = (P1K) p1jA01.A06;
                                int i14 = p14.A0A;
                                int i15 = p14.A0B;
                                int i16 = p14.A07;
                                int i17 = p14.A02;
                                int i18 = p14.A00;
                                int i19 = p14.A01;
                                C24750yX.A0G(p1k, 2);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C24750yX.A0G(c207489t1, 11);
                                map3.put("avg_av_sync_delta_ms", A01("avg_frame_display_time_ms", A01("avg_frame_rendering_time_ms", A01("avg_decoding_time_media_composition_ms", A01("max_decoding_time_ms", A01("avg_decoding_time_ms", A01("avg_video_demux_time_ms", A01("frame_redraw_count", String.valueOf(j9), map3, i7), map3, millis2), map3, millis3), map3, i8), map3, millis), map3, millis4), map3, millis5));
                                map3.put("avg_cold_start_latency_ms", String.valueOf(this.A08));
                                map3.put("current_audio_track_position_ns", String.valueOf(c207489t1.A01));
                                map3.put("target_audio_track_position_ns_time_stamp_based", String.valueOf(c207489t1.A02));
                                String strA01 = A01("audio_timestamp_clock_diff_ns_max", String.valueOf(c207489t1.A00), map3, 0);
                                map3.put("audio_timestamp_clock_diff_negative_count", strA01);
                                map3.put("audio_timestamp_clock_diff_100_ms_count", strA01);
                                map3.put("audio_timestamp_clock_diff_200_ms_count", strA01);
                                map3.put("audio_timestamp_clock_diff_500_ms_count", strA01);
                                map3.put("audio_timestamp_clock_diff_1000_ms_count", strA01);
                                map3.put("audio_timestamp_clock_diff_bad_count", strA01);
                                A06(p1k2, p1k, this, null, null, map3, i18, i13, i11, i10, i9, i19, -1, i17, i12, -1, i14, i15, i16);
                            }
                            C54044Qmv c54044Qmv = this.A0L.A0C;
                            if (c54044Qmv == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            Map map4 = new QW7(c54044Qmv).A00;
                            C54094Qom c54094Qom2 = this.A11;
                            Integer numValueOf2 = null;
                            if (c54094Qom2 != null) {
                                long j10 = c54094Qom2.A0e.get() > 0 ? c54094Qom2.A0g.get() / r4.get() : 0L;
                                int i20 = c54094Qom2.A03;
                                long j11 = i20 > 0 ? c54094Qom2.A0C / i20 : 0L;
                                TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                                timeUnit2.toMillis(j11);
                                int i21 = c54094Qom2.A01;
                                long j12 = i21 > 0 ? c54094Qom2.A09 / i21 : 0L;
                                int i22 = c54094Qom2.A02;
                                long j13 = i22 > 0 ? c54094Qom2.A0B / i22 : 0L;
                                Map mapA122 = C18N.A12(PfR.A05, c54094Qom2.A0c);
                                int iA00 = C54063QnV.A00((mapA122 == null || (collectionValues = mapA122.values()) == null) ? AnonymousClass001.A0t() : AnonymousClass001.A0v(collectionValues));
                                C207489t1 c207489t12 = new C207489t1();
                                c207489t12.A02 = -1L;
                                c207489t12.A01 = -1L;
                                c207489t12.A00 = -1L;
                                C54033Qme c54033Qme3 = c54094Qom2.A0E;
                                if (c54033Qme3 != null && (ahuB9Y = c54033Qme3.A0F.A02.B9Y()) != null) {
                                    c207489t12 = ahuB9Y.A0E;
                                }
                                timeUnit2.toMillis(j10);
                                timeUnit2.toMillis(c54094Qom2.A0f.get());
                                timeUnit2.toMillis(j12);
                                timeUnit2.toMillis(j13);
                                C24750yX.A0G((P1K) c54094Qom2.A0W.A01().A00, 2);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C24750yX.A0G(c207489t12, 11);
                                numValueOf = Integer.valueOf(iA00);
                            } else {
                                numValueOf = null;
                            }
                            map4.put("max_video_overlap_count", String.valueOf(numValueOf));
                            C54094Qom c54094Qom3 = this.A11;
                            if (c54094Qom3 != null && (c54033Qme = c54094Qom3.A0E) != null) {
                                Map map5 = c54033Qme.A09;
                                numValueOf2 = Integer.valueOf(map5 != null ? C54063QnV.A00(AbstractC12100Xa.A0g(map5.values())) : 0);
                            }
                            map4.put("max_audio_overlap_count", String.valueOf(numValueOf2));
                            map3.put("creation_feature_params", AbstractC44811L6q.A0j(map4));
                            HandlerThread handlerThread = this.A0Y;
                            if (handlerThread.isInterrupted() && this.A0L.A0E.A0a()) {
                                Thread.interrupted();
                            }
                            A0O(false);
                            if (A0Q() && !this.A0L.A09.A01()) {
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                try {
                                    A0D(this);
                                } catch (Throwable th3) {
                                    AbstractC93744aC.A1M(th3, "media_accuracy_validation_error", mapA0w);
                                }
                                if (this.A0T) {
                                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append("Release timeout before doRelease completion duration: ");
                                    sbA0k.append(jCurrentTimeMillis3 - jCurrentTimeMillis2);
                                    sbA0k.append(" ms, start time: ");
                                    sbA0k.append(jCurrentTimeMillis2);
                                    sbA0k.append(" ms, end time: ");
                                    sbA0k.append(jCurrentTimeMillis3);
                                    sbA0k.append(" ms");
                                    AbstractC93744aC.A1M(sbA0k, "media_accuracy_validation_timeout", mapA0w);
                                }
                            }
                            A0J(EnumC52188Pet.A08);
                            this.A0K = null;
                            this.A0J = null;
                            this.A0B = null;
                            handlerThread.quit();
                            A03();
                            if (this.A0L.A0E.A11()) {
                                A04();
                                this.A0M = null;
                            }
                            if (c53904QiK != null) {
                                c53904QiK.A04 = -1L;
                                c53904QiK.A06 = -1L;
                                c53904QiK.A0F.clear();
                                c53904QiK.A0G.clear();
                                c53904QiK.A0H.clear();
                                c53904QiK.A0E.clear();
                                c53904QiK.A0N.set(false);
                            }
                            return false;
                        } finally {
                            A0E(this, "doRelease complete");
                            this.A0S = true;
                            this.A06 = (int) AbstractC50863Ofy.A0K(jCurrentTimeMillis);
                            this.A0X.open();
                            if (this.A0v && (scheduledFuture = this.A0Q) != null) {
                                scheduledFuture.cancel(true);
                            }
                            A0N(mapA0w);
                        }
                    case 3:
                        if (obj == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        A0K((Long) obj);
                        return false;
                    case 4:
                        A0F(this, "doStop", new Object[0]);
                        if (A0R()) {
                            A0O(false);
                            C51764P1g c51764P1g2 = this.A0F;
                            if (c51764P1g2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            c53542QNh = new C53542QNh(this, C0RG.A1G, Long.valueOf(c51764P1g2.A02(TimeUnit.MICROSECONDS)));
                            A0B(c53542QNh, false);
                            return false;
                        }
                        return false;
                    case 5:
                        A0O(true);
                        return false;
                    case 6:
                        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Boolean");
                        A0P(AnonymousClass001.A1U(obj));
                        return false;
                    case 7:
                        if (obj == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        A0B((C53542QNh) obj, true);
                        return false;
                    case 8:
                        if (obj == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C51764P1g c51764P1g3 = (C51764P1g) obj;
                        A0F(this, "doSetPlayTimeRange: timeRange=%s", c51764P1g3);
                        TimeUnit timeUnit3 = TimeUnit.MICROSECONDS;
                        long jA02 = c51764P1g3.A02(timeUnit3) >= 0 ? c51764P1g3.A02(timeUnit3) : 0L;
                        long jMin = c51764P1g3.A01(timeUnit3) >= 0 ? (long) Math.min(c51764P1g3.A01(timeUnit3), this.A07) : this.A07;
                        Long lValueOf8 = Long.valueOf(jA02);
                        Long lValueOf9 = Long.valueOf(jMin);
                        A0F(this, "doSetPlayTimeRange: adjustedStartTime=%d, adjustedEndTime=%d", lValueOf8, lValueOf9);
                        if (jA02 > jMin) {
                            A0F(this, "doSetPlayTimeRange: play time range start time bigger than end time. adjustedStartTime: %d, adjustedEndTime: %d, totalDuration: %d, timeRange.start: %d, timeRange.end: %d", lValueOf8, lValueOf9, Long.valueOf(this.A07), Long.valueOf(c51764P1g3.A02(timeUnit3)), Long.valueOf(c51764P1g3.A01(timeUnit3)));
                            throw AnonymousClass001.A0L(C18N.A0x(Locale.US, "play time range start time bigger than end time. adjustedStartTime: %d, adjustedEndTime: %d, totalDuration: %d, timeRange.start: %d, timeRange.end: %d", Arrays.copyOf(new Object[]{lValueOf8, lValueOf9, Long.valueOf(this.A07), Long.valueOf(c51764P1g3.A02(timeUnit3)), Long.valueOf(c51764P1g3.A01(timeUnit3))}, 5)));
                        }
                        C51764P1g c51764P1g4 = new C51764P1g(timeUnit3, jA02, jMin);
                        this.A0F = c51764P1g4;
                        if (!c51764P1g4.A05(TimeUnit.NANOSECONDS, Ahq(), this.A0L.A0E.A2H())) {
                            A0E(this, "doSetPlayTimeRange: doSeek");
                            c53542QNh = new C53542QNh(this, C0RG.A0j, Long.valueOf(c51764P1g4.A02(timeUnit3)));
                            A0B(c53542QNh, false);
                            return false;
                        }
                        return false;
                    case 9:
                        if (obj == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        Object[] objArr = (Object[]) obj;
                        Object obj4 = objArr[0];
                        C24750yX.A0K(obj4, "null cannot be cast to non-null type com.facebook.videolite.transcoder.base.composition.MediaComposition");
                        C54044Qmv c54044Qmv2 = (C54044Qmv) obj4;
                        Object obj5 = objArr[1];
                        String strA00 = AbstractC44809L6o.A00(0);
                        C24750yX.A0K(obj5, strA00);
                        long jA08 = AbstractC93734aB.A08(obj5);
                        Object obj6 = objArr[2];
                        C24750yX.A0K(obj6, strA00);
                        long jA082 = AbstractC93734aB.A08(obj6);
                        if (this.A0L.A0E.A19() && jA08 == -1) {
                            jA08 = Ahq();
                        }
                        try {
                            EnumC52188Pet enumC52188Pet = this.A12;
                            A0F(this, "doUpdateMediaComposition: mediaComposition=%s, oldState=%s", c54044Qmv2.toString(), enumC52188Pet);
                            A0O(false);
                            this.A0L = QZ6.A00(c54044Qmv2, this.A0L);
                            this.A0F = null;
                            Long lValueOf10 = Long.valueOf(jA08);
                            A0K(lValueOf10);
                            if (enumC52188Pet == EnumC52188Pet.A05) {
                                A05();
                            } else {
                                A0J(EnumC52188Pet.A03);
                            }
                            int iA0K2 = (int) AbstractC50863Ofy.A0K(jA082);
                            this.A0l.A01(iA0K2);
                            A0F(this, "logUpdateMediaComposition: seekToPositionNs=%s, mediaCompositionUpdateTimeMs=%s", lValueOf10, Integer.valueOf(iA0K2));
                            A08(c54044Qmv2, iA0K2, jA08);
                            return false;
                        } catch (Throwable th4) {
                            int iA0K3 = (int) AbstractC50863Ofy.A0K(jA082);
                            this.A0l.A01(iA0K3);
                            A0F(this, "logUpdateMediaComposition: seekToPositionNs=%s, mediaCompositionUpdateTimeMs=%s", Long.valueOf(jA08), Integer.valueOf(iA0K3));
                            A08(c54044Qmv2, iA0K3, jA08);
                            throw th4;
                        }
                    case 10:
                        if (obj == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        A0F(this, "processUpdateMediaEffect", new Object[0]);
                        Object[] objArr2 = (Object[]) obj;
                        Object obj7 = objArr2[0];
                        C24750yX.A0K(obj7, "null cannot be cast to non-null type com.facebook.videolite.transcoder.base.composition.MediaComposition");
                        C54044Qmv c54044Qmv3 = (C54044Qmv) obj7;
                        Object obj8 = objArr2[1];
                        C24750yX.A0K(obj8, AbstractC44809L6o.A00(0));
                        long jA083 = AbstractC93734aB.A08(obj8);
                        A0E(this, AnonymousClass001.A0Z(c54044Qmv3, "doUpdateAudioEffects: ", AnonymousClass001.A0k()));
                        this.A0L = QZ6.A00(c54044Qmv3, this.A0L);
                        C54094Qom c54094Qom4 = this.A11;
                        if (c54094Qom4 != null) {
                            A0E(this, "doUpdateAudioEffects mMultipleTrackCoordinatorRealtime.updateAudioEffects");
                            C24750yX.A0G(c54044Qmv3, 0);
                            C54033Qme c54033Qme4 = c54094Qom4.A0E;
                            if (c54033Qme4 != null) {
                                AbstractC93734aB.A1I(c54033Qme4.A0D, c54044Qmv3, 8);
                            }
                        }
                        iA0K = (int) AbstractC50863Ofy.A0K(jA083);
                        c53585QPt = this.A0n;
                        c53585QPt.A01(iA0K);
                        return false;
                    case 11:
                        if (obj == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        A0F(this, "processUpdateMediaEffect", new Object[0]);
                        Object[] objArr3 = (Object[]) obj;
                        Object obj9 = objArr3[0];
                        C24750yX.A0K(obj9, "null cannot be cast to non-null type com.facebook.videolite.transcoder.base.composition.MediaComposition");
                        C54044Qmv c54044Qmv4 = (C54044Qmv) obj9;
                        Object obj10 = objArr3[1];
                        C24750yX.A0K(obj10, AbstractC44809L6o.A00(0));
                        long jA084 = AbstractC93734aB.A08(obj10);
                        A0E(this, AnonymousClass001.A0Z(c54044Qmv4, "doUpdateVideoEffects: ", AnonymousClass001.A0k()));
                        this.A0L = QZ6.A00(c54044Qmv4, this.A0L);
                        C54094Qom c54094Qom5 = this.A11;
                        if (c54094Qom5 != null) {
                            A0E(this, "doUpdateVideoEffects mMultipleTrackCoordinatorRealtime.updateVideoEffects");
                            C24750yX.A0G(c54044Qmv4, 0);
                            c54094Qom5.A0I = QZ6.A00(c54044Qmv4, c54094Qom5.A0I);
                            C54094Qom.A0E(c54094Qom5, true);
                            C54033Qme c54033Qme5 = c54094Qom5.A0E;
                            if (c54033Qme5 != null) {
                                AbstractC93734aB.A1I(c54033Qme5.A0D, c54044Qmv4, 8);
                            }
                            A0C(this);
                        }
                        iA0K = (int) AbstractC50863Ofy.A0K(jA084);
                        c53585QPt = this.A0m;
                        c53585QPt.A01(iA0K);
                        return false;
                    case 12:
                        if (obj == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        Object[] objArr4 = (Object[]) obj;
                        Object obj11 = objArr4[1];
                        InterfaceC55821RqH interfaceC55821RqH = obj11 != null ? (InterfaceC55821RqH) obj11 : null;
                        Object obj12 = objArr4[2];
                        String str = obj12 != null ? (String) obj12 : null;
                        Object obj13 = objArr4[0];
                        C24750yX.A0K(obj13, "null cannot be cast to non-null type com.facebook.videocodec.effects.renderers.common.RendererEvent");
                        A07((InterfaceC55820RqG) obj13, interfaceC55821RqH, str);
                        return false;
                    case 13:
                        if (obj == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        A0F(this, "processUpdateTrim", new Object[0]);
                        Object[] objArr5 = (Object[]) obj;
                        Object obj14 = objArr5[0];
                        AbstractC44810L6p.A1J(obj14);
                        String str2 = (String) obj14;
                        Object obj15 = objArr5[1];
                        C24750yX.A0K(obj15, "null cannot be cast to non-null type com.facebook.videolite.transcoder.base.TimeRange");
                        C51764P1g c51764P1g5 = (C51764P1g) obj15;
                        A0E(this, AbstractC10760Rg.A0Z("doUpdateTrim ", str2));
                        C54044Qmv c54044Qmv5 = this.A0L.A0C;
                        if (c54044Qmv5 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C54094Qom c54094Qom6 = this.A11;
                        if (c54094Qom6 != null) {
                            A0O(false);
                            PfR pfR = PfR.A05;
                            if (c54044Qmv5.A08(pfR, str2) == null) {
                                throw AbstractC10760Rg.A04("Can Not Find Track: ", str2);
                            }
                            C24750yX.A0G(str2, 0);
                            HashMap map6 = c54094Qom6.A0Y;
                            C51764P1g c51764P1g6 = (C51764P1g) map6.get(str2);
                            C51764P1g c51764P1g7 = c51764P1g6;
                            if (c51764P1g6 == null) {
                                Object obj16 = c54094Qom6.A0c.get(pfR);
                                if (obj16 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                Iterator itA12 = AnonymousClass001.A12((Map) obj16);
                                while (true) {
                                    if (!itA12.hasNext()) {
                                        break;
                                    } else {
                                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                        Object key = entryA13.getKey();
                                        c51764P1g7 = (C51764P1g) entryA13.getValue();
                                        if (C24750yX.areEqual(key, str2)) {
                                            if (c51764P1g7 != null) {
                                            }
                                        }
                                    }
                                }
                            }
                            C24750yX.A0G(c51764P1g5, 1);
                            C54094Qom.A0F("updateTrim", new Object[0]);
                            map6.put(str2, c51764P1g5);
                            boolean zA1A = c54094Qom6.A0I.A0E.A1A();
                            Future futureA01 = c54094Qom6.A0T.A01(pfR, str2);
                            Map map7 = c54094Qom6.A0c;
                            Object obj17 = map7.get(pfR);
                            if (!zA1A) {
                                if (obj17 != null && (obj2 = (map = (Map) obj17).get(str2)) != null) {
                                    C51764P1g c51764P1g8 = (C51764P1g) obj2;
                                    Iterator itA122 = AnonymousClass001.A12(map);
                                    jA00 = 0;
                                    long jA002 = 0;
                                    while (itA122.hasNext()) {
                                        Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                                        Object key2 = entryA132.getKey();
                                        C51764P1g c51764P1g9 = (C51764P1g) entryA132.getValue();
                                        if (c51764P1g9 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        if (C24750yX.areEqual(key2, str2)) {
                                            TimeUnit timeUnit4 = TimeUnit.NANOSECONDS;
                                            jA002 = c51764P1g5.A00(timeUnit4) - c51764P1g9.A00(timeUnit4);
                                            c51764P1g = new C51764P1g(timeUnit4, c51764P1g9.A02(timeUnit4), c51764P1g9.A01(timeUnit4) + jA002);
                                        } else {
                                            C24750yX.A0G(c51764P1g8, 0);
                                            TimeUnit timeUnit5 = TimeUnit.NANOSECONDS;
                                            if (c51764P1g9.A02(timeUnit5) >= c51764P1g8.A01(timeUnit5)) {
                                                c51764P1g = new C51764P1g(timeUnit5, c51764P1g9.A02(timeUnit5) + jA002, c51764P1g9.A01(timeUnit5) + jA002);
                                            } else {
                                                jA00 += c51764P1g9.A00(TimeUnit.MICROSECONDS);
                                            }
                                        }
                                        map.put(key2, c51764P1g);
                                        jA00 += c51764P1g9.A00(TimeUnit.MICROSECONDS);
                                    }
                                }
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            if (obj17 != null && (obj3 = (map2 = (Map) obj17).get(str2)) != null) {
                                C51764P1g c51764P1g10 = (C51764P1g) obj3;
                                TimeUnit timeUnit6 = TimeUnit.NANOSECONDS;
                                long jA003 = c51764P1g5.A00(timeUnit6) - c51764P1g10.A00(timeUnit6);
                                C51764P1g c51764P1gA00 = C53977QkE.A00(c51764P1g10, timeUnit6, jA003);
                                map2.put(str2, c51764P1gA00);
                                TimeUnit timeUnit7 = TimeUnit.MICROSECONDS;
                                jA00 = c51764P1gA00.A01(timeUnit7);
                                if (jA003 != 0) {
                                    C54094Qom.A0D(c54094Qom6, str2, new C29698Dwr(jA003, 3));
                                }
                                C54044Qmv c54044Qmv6 = c54094Qom6.A0I.A0C;
                                if (c54044Qmv6 == null || (c53778QaxA08 = c54044Qmv6.A08(pfR, str2)) == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                long jA022 = AbstractC50864Ofz.A0e(c53778QaxA08.A04, 0).A03.A02(timeUnit6) - c51764P1g5.A02(timeUnit6);
                                if (jA022 < 0) {
                                    jA022 = 0;
                                }
                                Iterator itA123 = AnonymousClass001.A12(map2);
                                while (itA123.hasNext()) {
                                    Map.Entry entryA133 = AnonymousClass001.A13(itA123);
                                    String strA0j = AnonymousClass001.A0j(entryA133);
                                    entryA133.getValue();
                                    C10700Qz c10700Qz = new C10700Qz();
                                    if (!C24750yX.areEqual(strA0j, str2)) {
                                        C51764P1g c51764P1g11 = (C51764P1g) map2.get(strA0j);
                                        if (c51764P1g11 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        if (c51764P1g11.A02(timeUnit6) >= c51764P1g10.A01(timeUnit6)) {
                                            map2.put(strA0j, C53977QkE.A01(c51764P1g11, timeUnit6, jA003));
                                            c10700Qz.element = jA003;
                                        } else if (c51764P1g11.A02(timeUnit6) > c51764P1g10.A02(timeUnit6) && c51764P1g11.A04(c51764P1g10, true)) {
                                            map2.put(strA0j, C53977QkE.A01(c51764P1g11, timeUnit6, jA022));
                                            c10700Qz.element = jA022;
                                        }
                                        if (c10700Qz.element != 0) {
                                            C54094Qom.A0D(c54094Qom6, strA0j, new C22611AoV(c10700Qz, 3));
                                        }
                                    }
                                    Object obj18 = map2.get(strA0j);
                                    if (obj18 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    jA00 = Math.max(jA00, ((C51764P1g) obj18).A01(timeUnit7));
                                }
                            }
                            throw AnonymousClass001.A0P("Required value was null.");
                            c54094Qom6.A0o = jA00;
                            AbstractC53766Qae abstractC53766Qae2 = c54094Qom6.A0H;
                            if (abstractC53766Qae2 != null) {
                                abstractC53766Qae2.A00();
                            }
                            c54094Qom6.A0H = C54063QnV.A01(new C54569RBe(c54094Qom6), new C54571RBg(c54094Qom6), c54094Qom6.A0I.A0E, map7);
                            if (zA1A) {
                                C54094Qom.A0E(c54094Qom6, false);
                            } else {
                                AbstractC53766Qae abstractC53766Qae3 = c54094Qom6.A0G;
                                if (abstractC53766Qae3 != null) {
                                    abstractC53766Qae3.A00();
                                }
                                c54094Qom6.A0G = null;
                            }
                            if (futureA01 != null) {
                                InterfaceC56028RuZ interfaceC56028RuZ = (InterfaceC56028RuZ) futureA01.get();
                                C54094Qom.A0F("demuxDecodeWrapper.updateTrim timeRange=%s", c51764P1g5);
                                interfaceC56028RuZ.DJZ(c51764P1g5);
                            }
                            TimeUnit timeUnit8 = TimeUnit.MICROSECONDS;
                            long jA004 = this.A07 + (c51764P1g5.A00(timeUnit8) - c51764P1g7.A00(timeUnit8));
                            this.A07 = jA004;
                            this.A0F = new C51764P1g(timeUnit8, 0L, jA004);
                            return false;
                        }
                        return false;
                    case 14:
                        if (obj == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        A0F(this, "processUpdateMediaEffect", new Object[0]);
                        Object[] objArr6 = (Object[]) obj;
                        C07260Aa.A02(this.A0u).remove(objArr6[3]);
                        Object obj19 = objArr6[0];
                        C24750yX.A0K(obj19, "null cannot be cast to non-null type com.facebook.videolite.transcoder.base.TrackType");
                        PfR pfR2 = (PfR) obj19;
                        C51764P1g c51764P1g12 = (C51764P1g) objArr6[1];
                        MediaEffect mediaEffect2 = (MediaEffect) objArr6[2];
                        Object obj20 = objArr6[3];
                        AbstractC44810L6p.A1J(obj20);
                        String str3 = (String) obj20;
                        Object obj21 = objArr6[4];
                        C24750yX.A0K(obj21, AbstractC44809L6o.A00(0));
                        long jA085 = AbstractC93734aB.A08(obj21);
                        A0F(this, "doUpdateEffect", new Object[0]);
                        C54044Qmv c54044Qmv7 = this.A0L.A0C;
                        if (c54044Qmv7 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (c51764P1g12 != null || mediaEffect2 != null) {
                            if (C54044Qmv.A04(pfR2, str3, c54044Qmv7.A01, c54044Qmv7.A03)) {
                                HashMap map8 = (HashMap) c54044Qmv7.A01.get(pfR2);
                                if (map8 == null || !map8.containsKey(str3)) {
                                    HashMap map9 = (HashMap) c54044Qmv7.A03.get(pfR2);
                                    if (map9 != null) {
                                        Iterator itA10 = AnonymousClass001.A10(map9);
                                        while (itA10.hasNext() && !((C53778Qax) C18P.A0g(itA10)).A03(c51764P1g12, mediaEffect2, str3)) {
                                        }
                                    }
                                } else {
                                    C53906QiN c53906QiN = (C53906QiN) map8.get(str3);
                                    c53906QiN.getClass();
                                    MediaEffect mediaEffect3 = c53906QiN.A01;
                                    C53906QiN c53906QiN2 = (C53906QiN) map8.get(str3);
                                    c53906QiN2.getClass();
                                    C51764P1g c51764P1g13 = c53906QiN2.A00;
                                    if (c51764P1g12 != null) {
                                        mediaEffect3.A03(c51764P1g12);
                                        if (!c51764P1g13.equals(c51764P1g12)) {
                                            c51764P1g13.A01 = c51764P1g12.A01;
                                            c51764P1g13.A00 = c51764P1g12.A00;
                                            c51764P1g13.A02 = c51764P1g12.A02;
                                        }
                                    }
                                    if (mediaEffect2 != null && !mediaEffect3.equals(mediaEffect2) && mediaEffect3.A07(mediaEffect2)) {
                                        MediaEffect.A00(mediaEffect3, mediaEffect3);
                                    }
                                }
                            }
                            if (c51764P1g12 != null) {
                                C54094Qom c54094Qom7 = this.A11;
                                if (c54094Qom7 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                AbstractC53766Qae abstractC53766Qae4 = c54094Qom7.A0G;
                                if (abstractC53766Qae4 != null) {
                                    Queue queue = abstractC53766Qae4.A02;
                                    queue.clear();
                                    queue.addAll(abstractC53766Qae4.A01);
                                }
                                C54033Qme c54033Qme6 = c54094Qom7.A0E;
                                if (c54033Qme6 != null && (abstractC53766Qae = c54033Qme6.A06) != null) {
                                    Queue queue2 = abstractC53766Qae.A02;
                                    queue2.clear();
                                    queue2.addAll(abstractC53766Qae.A01);
                                }
                            }
                        }
                        this.A0o.A01((int) AbstractC50863Ofy.A0K(jA085));
                        A0C(this);
                        return false;
                    case 15:
                        if (obj == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        A0F(this, "processUpdateIgluEffectParameter", new Object[0]);
                        Object[] objArr7 = (Object[]) obj;
                        Object obj22 = objArr7[0];
                        String strA002 = C18M.A00(5);
                        C24750yX.A0K(obj22, strA002);
                        Object obj23 = objArr7[1];
                        C24750yX.A0K(obj23, strA002);
                        Object obj24 = objArr7[2];
                        C24750yX.A0K(obj24, AnonymousClass000.A00(76));
                        A0L(obj24, (String) obj22, (String) obj23);
                        return false;
                    case 16:
                        if (obj == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        A0F(this, "processUpdateIgluEffectParameterMap", new Object[0]);
                        Object[] objArr8 = (Object[]) obj;
                        Object obj25 = objArr8[0];
                        AbstractC44810L6p.A1J(obj25);
                        String str4 = (String) obj25;
                        Object obj26 = objArr8[1];
                        C24750yX.A0K(obj26, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                        Iterator itA124 = AnonymousClass001.A12(C07260Aa.A02(obj26));
                        while (itA124.hasNext()) {
                            Map.Entry entryA134 = AnonymousClass001.A13(itA124);
                            A0L(entryA134.getValue(), str4, AnonymousClass001.A0j(entryA134));
                        }
                        return false;
                    case 17:
                        if (obj == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        Object[] objArr9 = (Object[]) obj;
                        QRI qri = this.A0H;
                        if (qri != null) {
                            Object obj27 = objArr9[0];
                            C24750yX.A0K(obj27, "null cannot be cast to non-null type android.view.Surface");
                            Surface surface = (Surface) obj27;
                            C24750yX.A0G(surface, 0);
                            Iterator itA125 = AnonymousClass001.A12(qri.A0D);
                            while (itA125.hasNext()) {
                                InterfaceC56024RuU interfaceC56024RuU = AbstractC50865Og0.A0V(itA125).A00;
                                if (interfaceC56024RuU != null) {
                                    interfaceC56024RuU.DI1(surface);
                                }
                            }
                        }
                        return false;
                    case 18:
                        if (obj == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        A0F(this, "doUpdateFPS", new Object[0]);
                        Object obj28 = ((Object[]) obj)[0];
                        C24750yX.A0K(obj28, AnonymousClass000.A00(15));
                        int iIntValue = ((Integer) obj28).intValue();
                        C54094Qom c54094Qom8 = this.A11;
                        if (c54094Qom8 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        long jPow = (long) (Math.pow(10.0d, 6.0d) / iIntValue);
                        c54094Qom8.A06 = jPow;
                        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c54094Qom8.A0T.A01.get(PfR.A05);
                        if (concurrentHashMap != null) {
                            Iterator itA11 = AnonymousClass001.A11(concurrentHashMap);
                            while (itA11.hasNext()) {
                                ((InterfaceC56028RuZ) C18N.A0o(itA11)).DI7(jPow);
                            }
                        }
                        C53904QiK c53904QiK2 = c54094Qom8.A0V;
                        if (c53904QiK2 != null) {
                            c53904QiK2.A03(c54094Qom8.A06);
                        }
                        this.A01 = iIntValue;
                        return false;
                    case 19:
                        if (obj == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        A0F(this, "processRemoveKeyFrame", new Object[0]);
                        Object[] objArr10 = (Object[]) obj;
                        Object obj29 = objArr10[0];
                        AbstractC44810L6p.A1J(obj29);
                        String str5 = (String) obj29;
                        Object obj30 = objArr10[1];
                        C24750yX.A0K(obj30, AbstractC44809L6o.A00(0));
                        Long l = (Long) obj30;
                        A0F(this, "doRemoveKeyFrame", new Object[0]);
                        C54044Qmv c54044Qmv8 = this.A0L.A0C;
                        if (c54044Qmv8 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C53906QiN c53906QiNA09 = c54044Qmv8.A09(PfR.A05, str5);
                        if (c53906QiNA09 != null) {
                            mediaEffect = c53906QiNA09.A01;
                            mediaEffect.A01.remove(l);
                            if (mediaEffect.A01.size() > 0) {
                                Map.Entry entryFirstEntry = mediaEffect.A01.firstEntry();
                                C06D.A02(entryFirstEntry);
                                mediaEffect.A04((InterfaceC55544RkD) entryFirstEntry.getValue());
                            }
                            MediaEffect.A00(mediaEffect, mediaEffect);
                        }
                        A0C(this);
                        return false;
                    case 20:
                        if (obj == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        A0F(this, "processRemoveAllKeyFrames", new Object[0]);
                        Object obj31 = ((Object[]) obj)[0];
                        AbstractC44810L6p.A1J(obj31);
                        String str6 = (String) obj31;
                        A0F(this, "doRemoveAllKeyFrames", new Object[0]);
                        C54044Qmv c54044Qmv9 = this.A0L.A0C;
                        if (c54044Qmv9 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C53906QiN c53906QiNA092 = c54044Qmv9.A09(PfR.A05, str6);
                        if (c53906QiNA092 != null) {
                            mediaEffect = c53906QiNA092.A01;
                            mediaEffect.A01.clear();
                            if (mediaEffect.A01.size() > 0) {
                            }
                            MediaEffect.A00(mediaEffect, mediaEffect);
                        }
                        A0C(this);
                        return false;
                    case 21:
                        if (obj == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        A0F(this, "processSetKeyFrames", new Object[0]);
                        Object[] objArr11 = (Object[]) obj;
                        Object obj32 = objArr11[0];
                        AbstractC44810L6p.A1J(obj32);
                        String str7 = (String) obj32;
                        Object obj33 = objArr11[1];
                        C24750yX.A0K(obj33, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Long, com.facebook.videolite.transcoder.base.composition.MediaEffect.MediaEffectKeyFrame>");
                        Map map10 = (Map) obj33;
                        A0F(this, "doSetKeyFrames", new Object[0]);
                        C54044Qmv c54044Qmv10 = this.A0L.A0C;
                        if (c54044Qmv10 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C53906QiN c53906QiNA093 = c54044Qmv10.A09(PfR.A05, str7);
                        if (c53906QiNA093 != null) {
                            Iterator itA126 = AnonymousClass001.A12(map10);
                            while (itA126.hasNext()) {
                                Map.Entry entryA135 = AnonymousClass001.A13(itA126);
                                MediaEffect mediaEffect4 = c53906QiNA093.A01;
                                Long l2 = (Long) entryA135.getKey();
                                InterfaceC55544RkD interfaceC55544RkD = (InterfaceC55544RkD) entryA135.getValue();
                                if (mediaEffect4 instanceof P6T) {
                                    C24750yX.A0G(interfaceC55544RkD, 0);
                                    if (!(interfaceC55544RkD instanceof RB0)) {
                                        StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                        sbA0k2.append("Received invalid MediaEffectKeyFrame instance type Expected: ");
                                        sbA0k2.append(RB0.class);
                                        AnonymousClass001.A1D(interfaceC55544RkD, " Actual: ", sbA0k2);
                                        throw C18O.A0R(sbA0k2);
                                    }
                                } else if (mediaEffect4 instanceof P6K) {
                                    C24750yX.A0G(interfaceC55544RkD, 0);
                                    if (!(interfaceC55544RkD instanceof RB3)) {
                                        StringBuilder sbA0k3 = AnonymousClass001.A0k();
                                        sbA0k3.append("Received invalid MediaEffectKeyFrame instance type Expected: ");
                                        sbA0k3.append(RB3.class);
                                        AnonymousClass001.A1D(interfaceC55544RkD, " Actual: ", sbA0k3);
                                        throw C18O.A0R(sbA0k3);
                                    }
                                } else if (mediaEffect4 instanceof P6X) {
                                    C24750yX.A0G(interfaceC55544RkD, 0);
                                    if (!(interfaceC55544RkD instanceof RB2)) {
                                        StringBuilder sbA0k4 = AnonymousClass001.A0k();
                                        sbA0k4.append("Received invalid MediaEffectKeyFrame instance type Expected: ");
                                        sbA0k4.append(RB2.class);
                                        sbA0k4.append(" Actual: ");
                                        throw AnonymousClass001.A0M(AnonymousClass001.A0Y(interfaceC55544RkD), sbA0k4);
                                    }
                                } else if (mediaEffect4 instanceof P6Q) {
                                    C24750yX.A0G(interfaceC55544RkD, 0);
                                    if (!(interfaceC55544RkD instanceof RB3)) {
                                        StringBuilder sbA0k5 = AnonymousClass001.A0k();
                                        sbA0k5.append("Received invalid MediaEffectKeyFrame instance type Expected: ");
                                        sbA0k5.append(RB3.class);
                                        sbA0k5.append(" Actual: ");
                                        throw AnonymousClass001.A0M(AnonymousClass001.A0Y(interfaceC55544RkD), sbA0k5);
                                    }
                                } else {
                                    if (!(mediaEffect4 instanceof P6R)) {
                                        if (!(mediaEffect4 instanceof P6V)) {
                                            throw AnonymousClass001.A0T("Not implemented");
                                        }
                                        StringBuilder sbA13 = ECI.A13(interfaceC55544RkD);
                                        sbA13.append("Received invalid MediaEffectKeyFrame instance type Expected: ");
                                        sbA13.append(AbstractC54564RAz.class);
                                        sbA13.append(" Actual: ");
                                        throw AnonymousClass001.A0M(AnonymousClass001.A0Y(interfaceC55544RkD), sbA13);
                                    }
                                    C24750yX.A0G(interfaceC55544RkD, 0);
                                    if (!(interfaceC55544RkD instanceof RB1)) {
                                        StringBuilder sbA0k6 = AnonymousClass001.A0k();
                                        sbA0k6.append("Received invalid MediaEffectKeyFrame instance type Expected: ");
                                        sbA0k6.append(RB1.class);
                                        sbA0k6.append(" Actual: ");
                                        throw AnonymousClass001.A0M(AnonymousClass001.A0Y(interfaceC55544RkD), sbA0k6);
                                    }
                                }
                                mediaEffect4.A01.put(l2, interfaceC55544RkD);
                                if (mediaEffect4.A01.size() > 0) {
                                    Map.Entry entryFirstEntry2 = mediaEffect4.A01.firstEntry();
                                    C06D.A02(entryFirstEntry2);
                                    mediaEffect4.A04((InterfaceC55544RkD) entryFirstEntry2.getValue());
                                }
                                MediaEffect.A00(mediaEffect4, mediaEffect4);
                            }
                        }
                        A0C(this);
                        return false;
                    case 22:
                        if (obj != null) {
                            throw C18N.A16();
                        }
                        throw AnonymousClass001.A0P("Required value was null.");
                    default:
                        throw AnonymousClass001.A0P("unknown message");
                }
            }
        }
        A0F(this, "handleMessage: unknown message=%s", Integer.valueOf(i));
        throw C18O.A0V("unknown message ", i);
    }

    @Override // p000X.InterfaceC44622Kzg
    public boolean isPlaying() {
        return this.A12 == EnumC52188Pet.A05;
    }

    @Override // p000X.InterfaceC44622Kzg
    public void pause() {
        A0F(this, "pause", new Object[0]);
        C53904QiK c53904QiK = this.A0k;
        if (c53904QiK != null && c53904QiK.A0N.compareAndSet(false, true)) {
            c53904QiK.A0F.A00(-3L);
            c53904QiK.A0G.A00(-3L);
        }
        C53913QiV c53913QiV = this.A0G;
        if (c53913QiV != null) {
            A0F(this, "maybeCancelReverse mMediaCompositionNormalizationUtil.cancel", new Object[0]);
            c53913QiV.A03();
        }
        A09(Pf0.A05);
        A09(Pf0.A03);
        A0A(Pf0.A04, null, 0L);
    }

    @Override // p000X.InterfaceC44622Kzg
    public void release() {
        A0F(this, "release", new Object[0]);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("removeAllMessages: ");
        EnumEntries enumEntries = Pf0.A00;
        A0E(this, AnonymousClass001.A0b(enumEntries.toArray(new Pf0[0]), sbA0k));
        Iterator<E> it = enumEntries.iterator();
        while (it.hasNext()) {
            A09((Pf0) it.next());
        }
        C54094Qom c54094Qom = this.A11;
        if (c54094Qom != null) {
            A0E(this, "release multipleTrackCoordinatorRealtime.cancel");
            c54094Qom.A0M();
        }
        C53913QiV c53913QiV = this.A0G;
        if (c53913QiV != null) {
            A0F(this, "maybeCancelReverse mMediaCompositionNormalizationUtil.cancel", new Object[0]);
            c53913QiV.A03();
        }
        if (this.A0L.A0E.A0a()) {
            this.A0Y.interrupt();
        }
        if (this.A0v) {
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1);
            this.A0P = scheduledExecutorServiceNewScheduledThreadPool;
            this.A0Q = scheduledExecutorServiceNewScheduledThreadPool.schedule(new ROJ(this), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
        }
        A0A(Pf0.A07, null, 0L);
        this.A0X.block(this.A0L.A0E.A09());
        if (this.A0S) {
            if (this.A0w) {
                NP0 np0 = NP0.A09;
                np0.A05(np0.A05, "player");
                return;
            }
            return;
        }
        this.A0T = true;
        if (this.A0L.A0E.A12()) {
            return;
        }
        A0F(this, "release timed out", new Object[0]);
        A0G(this, new TimeoutException("release timed out"));
    }
}
