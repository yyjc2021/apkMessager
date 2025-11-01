package androidx.media3.exoplayer.audio;

import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.media3.common.util.Util;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.smartcapture.logging.CardDataLogger;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.lang.reflect.Method;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import org.webrtc.legacy.MediaCodecVideoDecoder;
import p000X.AbstractC10760Rg;
import p000X.AbstractC116205dI;
import p000X.AbstractC116545dq;
import p000X.AbstractC116625dy;
import p000X.AbstractC133526Pd;
import p000X.AbstractC29171Hy;
import p000X.AbstractC52902PvQ;
import p000X.AbstractC54025QmU;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C132226Ka;
import p000X.C132246Kc;
import p000X.C132256Kd;
import p000X.C132276Kf;
import p000X.C132286Kh;
import p000X.C132296Ki;
import p000X.C132306Kj;
import p000X.C132316Kk;
import p000X.C132326Kl;
import p000X.C132336Km;
import p000X.C132346Kn;
import p000X.C132356Ko;
import p000X.C132366Kp;
import p000X.C132376Kq;
import p000X.C132756Mc;
import p000X.C133496Pa;
import p000X.C133536Pe;
import p000X.C133546Pf;
import p000X.C133556Pg;
import p000X.C155227Mv;
import p000X.C155237Mw;
import p000X.C155717Os;
import p000X.C18O;
import p000X.C1TD;
import p000X.C52303PkH;
import p000X.C52310PkP;
import p000X.C6JR;
import p000X.C6K1;
import p000X.C6KY;
import p000X.C6KZ;
import p000X.C6M5;
import p000X.EnumC116615dx;
import p000X.InterfaceC111315Jt;
import p000X.InterfaceC161137gd;
import p000X.InterfaceC164897mw;
import p000X.InterfaceC56025RuW;
import p000X.InterfaceC56035Ruj;
import p000X.MMF;
import p000X.QDG;
import p000X.QPR;
import p000X.QSa;
import p000X.ThreadFactoryC51032Oiq;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class DefaultAudioSink implements InterfaceC56025RuW {
    public static int A0m;
    public static ExecutorService A0n;
    public float A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public AudioTrack A05;
    public C132356Ko A06;
    public C6M5 A07;
    public InterfaceC164897mw A08;
    public C155717Os A09;
    public C133496Pa A0A;
    public C132366Kp A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public C6KZ[] A0H;
    public ByteBuffer[] A0I;
    public int A0J;
    public int A0K;
    public int A0L;
    public long A0M;
    public long A0N;
    public long A0O;
    public C132346Kn A0P;
    public C6K1 A0Q;
    public C133496Pa A0R;
    public C132366Kp A0S;
    public QPR A0T;
    public ByteBuffer A0U;
    public ByteBuffer A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public final InterfaceC161137gd A0a;
    public final C6JR A0b;
    public final C132296Ki A0c;
    public final ArrayDeque A0d;
    public final C6KY A0e;
    public final C132306Kj A0f;
    public final InterfaceC56035Ruj A0g;
    public final C132376Kq A0h;
    public final C132376Kq A0i;
    public final C132316Kk A0j;
    public final C6KZ[] A0k;
    public final C6KZ[] A0l;
    public static final Object A0p = new Object();
    public static AtomicInteger A0o = new AtomicInteger(0);

    public DefaultAudioSink(InterfaceC161137gd interfaceC161137gd, C6KY c6ky, InterfaceC56035Ruj interfaceC56035Ruj) {
        this.A0e = c6ky;
        this.A0a = interfaceC161137gd;
        this.A0g = interfaceC56035Ruj;
        C6JR c6jr = new C6JR(InterfaceC111315Jt.A00);
        this.A0b = c6jr;
        c6jr.A03();
        this.A0c = new C132296Ki(new C132286Kh(this));
        C132306Kj c132306Kj = new C132306Kj();
        this.A0f = c132306Kj;
        C132316Kk c132316Kk = new C132316Kk();
        this.A0j = c132316Kk;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new C132326Kl(), c132306Kj, c132316Kk);
        Collections.addAll(arrayList, ((C132226Ka) interfaceC161137gd).A02);
        this.A0l = (C6KZ[]) arrayList.toArray(new C6KZ[0]);
        this.A0k = new C6KZ[]{new C132336Km()};
        this.A00 = 1.0f;
        this.A0P = C132346Kn.A02;
        this.A01 = 0;
        this.A06 = new C132356Ko();
        C6K1 c6k1 = C6K1.A03;
        this.A0B = new C132366Kp(c6k1, 0L, 0L, false);
        this.A0Q = c6k1;
        this.A0J = -1;
        this.A0H = new C6KZ[0];
        this.A0I = new ByteBuffer[0];
        this.A0d = new ArrayDeque();
        this.A0h = new C132376Kq();
        this.A0i = new C132376Kq();
    }

    public static long A00(DefaultAudioSink defaultAudioSink) {
        return defaultAudioSink.A0A.A04 == 0 ? defaultAudioSink.A0O / r1.A05 : defaultAudioSink.A0N;
    }

    private AudioTrack A01(C133496Pa c133496Pa) throws C52310PkP {
        AudioTrack audioTrack;
        try {
            boolean z = this.A0G;
            C132346Kn c132346Kn = this.A0P;
            int i = this.A01;
            try {
                if (Util.A00 >= 29) {
                    audioTrack = C133496Pa.A01(c132346Kn, c133496Pa, i, z);
                } else {
                    AudioAttributes audioAttributesA00 = C133496Pa.A00(c132346Kn, z);
                    int i2 = c133496Pa.A06;
                    int i3 = c133496Pa.A02;
                    audioTrack = new AudioTrack(audioAttributesA00, new AudioFormat.Builder().setSampleRate(i2).setChannelMask(i3).setEncoding(c133496Pa.A03).build(), c133496Pa.A00, 1, i);
                }
                AtomicInteger atomicInteger = A0o;
                atomicInteger.incrementAndGet();
                int state = audioTrack.getState();
                if (state == 1) {
                    return audioTrack;
                }
                try {
                    audioTrack.release();
                    atomicInteger.decrementAndGet();
                } catch (Exception e) {
                    AbstractC116545dq.A05("DefaultAudioSink", String.format("buildAudioTrack: state=%d, audioTrackAllocated.get()=%d", Integer.valueOf(state), Integer.valueOf(atomicInteger.get())), e);
                }
                int i4 = c133496Pa.A06;
                int i5 = c133496Pa.A02;
                int i6 = c133496Pa.A00;
                throw new C52310PkP(c133496Pa.A07, null, state, i4, i5, i6, atomicInteger.get(), AbstractC93754aD.A1T(c133496Pa.A04, 1));
            } catch (IllegalArgumentException | UnsupportedOperationException e2) {
                int i7 = c133496Pa.A06;
                int i8 = c133496Pa.A02;
                int i9 = c133496Pa.A00;
                throw new C52310PkP(c133496Pa.A07, e2, 0, i7, i8, i9, A0o.get(), AbstractC93754aD.A1R(c133496Pa.A04));
            }
        } catch (C52310PkP e3) {
            InterfaceC164897mw interfaceC164897mw = this.A08;
            if (interfaceC164897mw != null) {
                interfaceC164897mw.BqL(e3);
            }
            throw e3;
        }
    }

    public static C132366Kp A02(DefaultAudioSink defaultAudioSink) {
        C132366Kp c132366Kp = defaultAudioSink.A0S;
        if (c132366Kp != null) {
            return c132366Kp;
        }
        ArrayDeque arrayDeque = defaultAudioSink.A0d;
        return !arrayDeque.isEmpty() ? (C132366Kp) arrayDeque.getLast() : defaultAudioSink.A0B;
    }

    private void A03() throws IllegalStateException {
        if (this.A0Z) {
            return;
        }
        this.A0Z = true;
        C132296Ki c132296Ki = this.A0c;
        long jA00 = A00(this);
        c132296Ki.A0I = C132296Ki.A00(c132296Ki);
        c132296Ki.A0J = SystemClock.elapsedRealtime() * 1000;
        c132296Ki.A06 = jA00;
        this.A05.stop();
    }

    private void A04() {
        this.A04 = 0L;
        this.A03 = 0L;
        this.A0O = 0L;
        this.A0N = 0L;
        int i = 0;
        this.A0Y = false;
        this.A0K = 0;
        this.A0B = new C132366Kp(A02(this).A02, 0L, 0L, A02(this).A03);
        this.A0M = 0L;
        this.A0S = null;
        this.A0d.clear();
        this.A0U = null;
        this.A0L = 0;
        this.A0V = null;
        this.A0Z = false;
        this.A0X = false;
        this.A0J = -1;
        this.A0j.A02 = 0L;
        while (true) {
            C6KZ[] c6kzArr = this.A0H;
            if (i >= c6kzArr.length) {
                return;
            }
            C6KZ c6kz = c6kzArr[i];
            c6kz.flush();
            this.A0I[i] = c6kz.B3i();
            i++;
        }
    }

    private void A05(long j) {
        C6K1 c6k1;
        boolean z;
        if (this.A0G || !"audio/raw".equals(this.A0A.A07.A0b)) {
            c6k1 = C6K1.A03;
        } else {
            InterfaceC161137gd interfaceC161137gd = this.A0a;
            c6k1 = A02(this).A02;
            C132256Kd c132256Kd = ((C132226Ka) interfaceC161137gd).A01;
            float f = c6k1.A01;
            if (c132256Kd.A01 != f) {
                c132256Kd.A01 = f;
                c132256Kd.A07 = true;
            }
            float f2 = c6k1.A00;
            if (c132256Kd.A00 != f2) {
                c132256Kd.A00 = f2;
                c132256Kd.A07 = true;
            }
        }
        if (this.A0G || !"audio/raw".equals(this.A0A.A07.A0b)) {
            z = false;
        } else {
            InterfaceC161137gd interfaceC161137gd2 = this.A0a;
            z = A02(this).A03;
            ((C132226Ka) interfaceC161137gd2).A00.A05 = z;
        }
        this.A0d.add(new C132366Kp(c6k1, Math.max(0L, j), (A00(this) * 1000000) / this.A0A.A06, z));
        C6KZ[] c6kzArr = this.A0A.A09;
        ArrayList arrayList = new ArrayList();
        for (C6KZ c6kz : c6kzArr) {
            if (c6kz.BV1()) {
                arrayList.add(c6kz);
            } else {
                c6kz.flush();
            }
        }
        int size = arrayList.size();
        this.A0H = (C6KZ[]) arrayList.toArray(new C6KZ[size]);
        this.A0I = new ByteBuffer[size];
        int i = 0;
        while (true) {
            C6KZ[] c6kzArr2 = this.A0H;
            if (i >= c6kzArr2.length) {
                break;
            }
            C6KZ c6kz2 = c6kzArr2[i];
            c6kz2.flush();
            this.A0I[i] = c6kz2.B3i();
            i++;
        }
        InterfaceC164897mw interfaceC164897mw = this.A08;
        if (interfaceC164897mw != null) {
            interfaceC164897mw.CUo(z);
        }
    }

    private void A06(long j) throws Exception {
        ByteBuffer byteBuffer;
        int length = this.A0H.length;
        int i = length;
        do {
            if (i <= 0) {
                byteBuffer = this.A0U;
                if (byteBuffer == null) {
                    byteBuffer = C6KZ.A00;
                }
            } else {
                byteBuffer = this.A0I[i - 1];
            }
            if (i == length) {
                A09(byteBuffer, j);
            } else {
                C6KZ c6kz = this.A0H[i];
                if (i > this.A0J) {
                    c6kz.CkS(byteBuffer);
                }
                ByteBuffer byteBufferB3i = c6kz.B3i();
                this.A0I[i] = byteBufferB3i;
                if (byteBufferB3i.hasRemaining()) {
                    i++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i--;
            }
        } while (i >= 0);
    }

    private void A07(AudioTrack audioTrack) {
        QPR qpr = this.A0T;
        if (qpr == null) {
            qpr = new QPR(this);
            this.A0T = qpr;
        }
        qpr.A00(audioTrack);
    }

    public static void A08(C6K1 c6k1, DefaultAudioSink defaultAudioSink, boolean z) {
        C132366Kp c132366KpA02 = A02(defaultAudioSink);
        if (c6k1.equals(c132366KpA02.A02) && z == c132366KpA02.A03) {
            return;
        }
        C132366Kp c132366Kp = new C132366Kp(c6k1, -9223372036854775807L, -9223372036854775807L, z);
        if (defaultAudioSink.A05 != null) {
            defaultAudioSink.A0S = c132366Kp;
        } else {
            defaultAudioSink.A0B = c132366Kp;
        }
    }

    private void A09(ByteBuffer byteBuffer, long j) throws Exception {
        int iWrite;
        InterfaceC164897mw interfaceC164897mw;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.A0V;
            if (byteBuffer2 == null) {
                this.A0V = byteBuffer;
            } else if (byteBuffer2 != byteBuffer) {
                AbstractC116205dI.A05(false);
                throw C0RU.createAndThrow();
            }
            int iRemaining = byteBuffer.remaining();
            int i = Util.A00;
            if (this.A0G) {
                AbstractC116205dI.A06(AnonymousClass001.A1N((j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1))));
                iWrite = this.A05.write(byteBuffer, iRemaining, 1, j * 1000);
            } else {
                iWrite = this.A05.write(byteBuffer, iRemaining, 1);
            }
            this.A02 = SystemClock.elapsedRealtime();
            if (iWrite < 0) {
                C155227Mv c155227Mv = new C155227Mv(this.A0A.A07, iWrite, (iWrite == -6 || iWrite == -32) && this.A0N > 0);
                InterfaceC164897mw interfaceC164897mw2 = this.A08;
                if (interfaceC164897mw2 != null) {
                    interfaceC164897mw2.BqL(c155227Mv);
                }
                if (c155227Mv.isRecoverable) {
                    throw c155227Mv;
                }
                this.A0i.A00(c155227Mv);
                return;
            }
            this.A0i.A00 = null;
            AudioTrack audioTrack = this.A05;
            if (i >= 29 && audioTrack.isOffloadedPlayback()) {
                if (this.A0N > 0) {
                    this.A0Y = false;
                }
                if (this.A0D && (interfaceC164897mw = this.A08) != null && iWrite < iRemaining && !this.A0Y) {
                    interfaceC164897mw.CIC();
                }
            }
            int i2 = this.A0A.A04;
            if (i2 == 0) {
                this.A0O += iWrite;
            }
            if (iWrite == iRemaining) {
                if (i2 != 0) {
                    AbstractC116205dI.A06(byteBuffer == this.A0U);
                    this.A0N += this.A0K * this.A0L;
                }
                this.A0V = null;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        if (r9.A0V != null) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0025 -> B:5:0x000a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0A() throws Exception {
        boolean z;
        C6KZ[] c6kzArr;
        int i = this.A0J;
        if (i != -1) {
            z = false;
            c6kzArr = this.A0H;
            if (i < c6kzArr.length) {
            }
            return false;
        }
        this.A0J = 0;
        i = 0;
        z = true;
        c6kzArr = this.A0H;
        if (i < c6kzArr.length) {
            C6KZ c6kz = c6kzArr[i];
            if (z) {
                c6kz.CkR();
            }
            A06(-9223372036854775807L);
            if (c6kz.BX2()) {
                i = this.A0J + 1;
                this.A0J = i;
                z = true;
                c6kzArr = this.A0H;
                if (i < c6kzArr.length) {
                    ByteBuffer byteBuffer = this.A0V;
                    if (byteBuffer != null) {
                        A09(byteBuffer, -9223372036854775807L);
                    }
                    this.A0J = -1;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC56025RuW
    public void AHY(C132756Mc c132756Mc) throws C155237Mw, NumberFormatException {
        C6KZ[] c6kzArr;
        int i;
        int iA01;
        int iA012;
        int iA013;
        int iA014;
        int i2;
        int iMax;
        int iA02;
        if ("audio/raw".equals(c132756Mc.A0b)) {
            int i3 = c132756Mc.A0H;
            AbstractC116205dI.A05(Util.A0S(i3));
            int i4 = c132756Mc.A06;
            iA013 = Util.A01(i3) * i4;
            c6kzArr = this.A0l;
            C132316Kk c132316Kk = this.A0j;
            int i5 = c132756Mc.A0B;
            int i6 = c132756Mc.A0C;
            c132316Kk.A01 = i5;
            c132316Kk.A00 = i6;
            C132246Kc c132246Kc = new C132246Kc(c132756Mc.A0L, i4, i3);
            for (C6KZ c6kz : c6kzArr) {
                try {
                    C132246Kc c132246KcAHR = c6kz.AHR(c132246Kc);
                    if (c6kz.BV1()) {
                        c132246Kc = c132246KcAHR;
                    }
                } catch (C52303PkH e) {
                    throw new C155237Mw(c132756Mc, e);
                }
            }
            iA01 = c132246Kc.A02;
            i = c132246Kc.A03;
            int i7 = c132246Kc.A01;
            iA012 = Util.A00(i7);
            iA014 = Util.A01(iA01) * i7;
            i2 = 0;
        } else {
            c6kzArr = new C6KZ[0];
            i = c132756Mc.A0L;
            Pair pairA00 = this.A0e.A00(c132756Mc);
            if (pairA00 == null) {
                throw new C155237Mw(c132756Mc, AnonymousClass001.A0Z(c132756Mc, "Unable to configure passthrough for: ", AnonymousClass001.A0k()));
            }
            iA01 = AnonymousClass001.A01(pairA00.first);
            iA012 = AnonymousClass001.A01(pairA00.second);
            iA013 = -1;
            iA014 = -1;
            i2 = 2;
        }
        if (iA01 == 0) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Invalid output encoding (mode=");
            sbA0k.append(i2);
            throw new C155237Mw(c132756Mc, AnonymousClass001.A0Z(c132756Mc, ") for: ", sbA0k));
        }
        if (iA012 == 0) {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append("Invalid output channel config (mode=");
            sbA0k2.append(i2);
            throw new C155237Mw(c132756Mc, AnonymousClass001.A0Z(c132756Mc, ") for: ", sbA0k2));
        }
        InterfaceC56035Ruj interfaceC56035Ruj = this.A0g;
        int minBufferSize = AudioTrack.getMinBufferSize(i, iA012, iA01);
        if (minBufferSize == -2) {
            AbstractC116205dI.A06(false);
            throw C0RU.createAndThrow();
        }
        int i8 = iA014 != -1 ? iA014 : 1;
        int i9 = c132756Mc.A05;
        C132276Kf c132276Kf = (C132276Kf) interfaceC56035Ruj;
        if (i2 != 0) {
            int i10 = iA01 == 5 ? MediaCodecVideoDecoder.DEQUEUE_INPUT_TIMEOUT : 250000;
            if (i9 == -1) {
                switch (iA01) {
                    case 5:
                        iA02 = 80000;
                        break;
                    case 6:
                    case 18:
                        iA02 = 768000;
                        break;
                    case 7:
                        iA02 = 192000;
                        break;
                    case 8:
                        iA02 = 2250000;
                        break;
                    case 9:
                        iA02 = 40000;
                        break;
                    case 10:
                        iA02 = LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
                        break;
                    case 11:
                        iA02 = 16000;
                        break;
                    case 12:
                        iA02 = 7000;
                        break;
                    case 13:
                    case 19:
                    default:
                        throw new IllegalArgumentException();
                    case 14:
                        iA02 = 3062500;
                        break;
                    case 15:
                        iA02 = 8000;
                        break;
                    case 16:
                        iA02 = 256000;
                        break;
                    case 17:
                        iA02 = 336000;
                        break;
                    case 20:
                        iA02 = 63750;
                        break;
                }
            } else {
                iA02 = AbstractC29171Hy.A02(RoundingMode.CEILING, i9, 8);
            }
            iMax = C1TD.A00((i10 * iA02) / 1000000);
        } else {
            long j = i;
            long j2 = i8;
            iMax = Math.max(C1TD.A00(((c132276Kf.A00 * j) * j2) / 1000000), Math.min(minBufferSize * c132276Kf.A01, C1TD.A00(((750000 * j) * j2) / 1000000)));
        }
        C133496Pa c133496Pa = new C133496Pa(c132756Mc, c6kzArr, iA013, i2, iA014, i, iA012, iA01, (((Math.max(minBufferSize, (int) (iMax * 1.0d)) + i8) - 1) / i8) * i8, this.A0G);
        if (this.A05 != null) {
            this.A0R = c133496Pa;
        } else {
            this.A0A = c133496Pa;
        }
    }

    @Override // p000X.InterfaceC56025RuW
    public void AQi() throws IllegalStateException {
        AbstractC116205dI.A06(this.A0W);
        if (this.A0G) {
            return;
        }
        this.A0G = true;
        flush();
    }

    @Override // p000X.InterfaceC56025RuW
    public void ASt() throws IllegalStateException {
        this.A0i.A00 = null;
        this.A0h.A00 = null;
        if (this.A05 != null) {
            A04();
            C132296Ki c132296Ki = this.A0c;
            AudioTrack audioTrack = c132296Ki.A0K;
            if (audioTrack == null) {
                AbstractC116205dI.A01(audioTrack);
                throw C0RU.createAndThrow();
            }
            if (audioTrack.getPlayState() == 3) {
                this.A05.pause();
            }
            this.A05.flush();
            c132296Ki.A0H = 0L;
            c132296Ki.A04 = 0;
            c132296Ki.A02 = 0;
            c132296Ki.A09 = 0L;
            c132296Ki.A0B = 0L;
            c132296Ki.A0E = 0L;
            c132296Ki.A0Q = false;
            c132296Ki.A0K = null;
            c132296Ki.A0L = null;
            AudioTrack audioTrack2 = this.A05;
            C133496Pa c133496Pa = this.A0A;
            c132296Ki.A01(audioTrack2, c133496Pa.A03, c133496Pa.A05, c133496Pa.A00);
            this.A0E = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b0, code lost:
    
        if (r15 != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00cd, code lost:
    
        if (r15 == false) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01c9 A[Catch: Exception -> 0x01d7, TRY_LEAVE, TryCatch #0 {Exception -> 0x01d7, blocks: (B:74:0x01a2, B:76:0x01c9), top: B:126:0x01a2 }] */
    @Override // p000X.InterfaceC56025RuW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long Ahr(boolean z) {
        boolean z2;
        long jA00;
        ArrayDeque arrayDeque;
        long jA08;
        long jA0F;
        long j;
        C133536Pe c133536Pe;
        Method method;
        long jMax;
        long j2;
        long j3;
        C132286Kh c132286Kh;
        StringBuilder sbA0k;
        String str;
        if (this.A05 == null || this.A0E) {
            return Long.MIN_VALUE;
        }
        C132296Ki c132296Ki = this.A0c;
        AudioTrack audioTrack = c132296Ki.A0K;
        AbstractC116205dI.A01(audioTrack);
        if (audioTrack.getPlayState() == 3) {
            long jNanoTime = System.nanoTime() / 1000;
            if (jNanoTime - c132296Ki.A09 >= LocationComponentOptions.STALE_STATE_DELAY_MS) {
                long jA002 = (C132296Ki.A00(c132296Ki) * 1000000) / c132296Ki.A03;
                long j4 = 0;
                if (jA002 != 0) {
                    long[] jArr = c132296Ki.A0T;
                    int i = c132296Ki.A02;
                    float f = c132296Ki.A00;
                    if (f != 1.0f) {
                        jA002 = Util.A09(f, jA002);
                    }
                    jArr[i] = jA002 - jNanoTime;
                    c132296Ki.A02 = (i + 1) % 10;
                    int i2 = c132296Ki.A04;
                    if (i2 < 10) {
                        i2++;
                        c132296Ki.A04 = i2;
                    }
                    c132296Ki.A09 = jNanoTime;
                    c132296Ki.A0H = 0L;
                    for (int i3 = 0; i3 < i2; i3++) {
                        j4 += jArr[i3] / i2;
                        c132296Ki.A0H = j4;
                    }
                    c133536Pe = c132296Ki.A0L;
                    AbstractC116205dI.A01(c133536Pe);
                    C133546Pf c133546Pf = c133536Pe.A05;
                    if (jNanoTime - c133536Pe.A03 >= c133536Pe.A04) {
                        c133536Pe.A03 = jNanoTime;
                        AudioTrack audioTrack2 = c133546Pf.A04;
                        AudioTimestamp audioTimestamp = c133546Pf.A03;
                        boolean timestamp = audioTrack2.getTimestamp(audioTimestamp);
                        if (timestamp) {
                            long j5 = audioTimestamp.framePosition;
                            if (c133546Pf.A01 > j5) {
                                c133546Pf.A02++;
                            }
                            c133546Pf.A01 = j5;
                            c133546Pf.A00 = j5 + (c133546Pf.A02 << 32);
                        }
                        int i4 = c133536Pe.A00;
                        if (i4 != 0) {
                            if (i4 != 1) {
                                if (i4 != 2) {
                                    if (i4 != 3) {
                                    }
                                }
                                c133536Pe.A00();
                            } else {
                                if (timestamp) {
                                    if (c133546Pf.A00 > c133536Pe.A01) {
                                        c133536Pe.A00 = 2;
                                        j2 = 10000000;
                                        c133536Pe.A04 = j2;
                                    }
                                    j3 = audioTimestamp.nanoTime / 1000;
                                    long j6 = c133546Pf.A00;
                                    long jA003 = C132296Ki.A00(c132296Ki) * 1000000;
                                    long j7 = c132296Ki.A03;
                                    long j8 = jA003 / j7;
                                    if (Math.abs(j3 - jNanoTime) <= 5000000) {
                                        c132286Kh = (C132286Kh) c132296Ki.A0S;
                                        sbA0k = AnonymousClass001.A0k();
                                        str = "Spurious audio timestamp (system clock mismatch): ";
                                    } else if (Math.abs(((j6 * 1000000) / j7) - j8) > 5000000) {
                                        c132286Kh = (C132286Kh) c132296Ki.A0S;
                                        sbA0k = AnonymousClass001.A0k();
                                        str = "Spurious audio timestamp (frame position mismatch): ";
                                    } else if (c133536Pe.A00 == 4) {
                                        c133536Pe.A00();
                                    }
                                    sbA0k.append(str);
                                    sbA0k.append(j6);
                                    sbA0k.append(", ");
                                    sbA0k.append(j3);
                                    sbA0k.append(", ");
                                    sbA0k.append(jNanoTime);
                                    sbA0k.append(", ");
                                    sbA0k.append(j8);
                                    sbA0k.append(", ");
                                    DefaultAudioSink defaultAudioSink = c132286Kh.A00;
                                    sbA0k.append(defaultAudioSink.A0A.A04 != 0 ? defaultAudioSink.A04 / r2.A01 : defaultAudioSink.A03);
                                    sbA0k.append(", ");
                                    sbA0k.append(A00(defaultAudioSink));
                                    AbstractC116545dq.A04("DefaultAudioSink", sbA0k.toString());
                                    c133536Pe.A00 = 4;
                                    c133536Pe.A04 = 500000L;
                                }
                                c133536Pe.A00();
                            }
                        } else if (timestamp) {
                            if (audioTimestamp.nanoTime / 1000 >= c133536Pe.A02) {
                                c133536Pe.A01 = c133546Pf.A00;
                                c133536Pe.A00 = 1;
                                j2 = LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
                                c133536Pe.A04 = j2;
                            }
                        } else if (jNanoTime - c133536Pe.A02 > 500000) {
                            c133536Pe.A00 = 3;
                            j2 = 10000000;
                            c133536Pe.A04 = j2;
                        }
                        if (timestamp) {
                            j3 = audioTimestamp.nanoTime / 1000;
                            long j62 = c133546Pf.A00;
                            long jA0032 = C132296Ki.A00(c132296Ki) * 1000000;
                            long j72 = c132296Ki.A03;
                            long j82 = jA0032 / j72;
                            if (Math.abs(j3 - jNanoTime) <= 5000000) {
                            }
                            sbA0k.append(str);
                            sbA0k.append(j62);
                            sbA0k.append(", ");
                            sbA0k.append(j3);
                            sbA0k.append(", ");
                            sbA0k.append(jNanoTime);
                            sbA0k.append(", ");
                            sbA0k.append(j82);
                            sbA0k.append(", ");
                            DefaultAudioSink defaultAudioSink2 = c132286Kh.A00;
                            sbA0k.append(defaultAudioSink2.A0A.A04 != 0 ? defaultAudioSink2.A04 / r2.A01 : defaultAudioSink2.A03);
                            sbA0k.append(", ");
                            sbA0k.append(A00(defaultAudioSink2));
                            AbstractC116545dq.A04("DefaultAudioSink", sbA0k.toString());
                            c133536Pe.A00 = 4;
                            c133536Pe.A04 = 500000L;
                        }
                    }
                    if (c132296Ki.A0O && (method = c132296Ki.A0M) != null && jNanoTime - c132296Ki.A08 >= 500000) {
                        try {
                            AbstractC116205dI.A01(c132296Ki.A0K);
                            long jIntValue = (((Integer) method.invoke(r0, null)).intValue() * 1000) - c132296Ki.A05;
                            c132296Ki.A0C = jIntValue;
                            jMax = Math.max(jIntValue, 0L);
                            c132296Ki.A0C = jMax;
                            if (jMax > 5000000) {
                                AbstractC116545dq.A04("DefaultAudioSink", AbstractC10760Rg.A0W("Ignoring impossibly large audio latency: ", jMax));
                                c132296Ki.A0C = 0L;
                            }
                        } catch (Exception unused) {
                            c132296Ki.A0M = null;
                        }
                        c132296Ki.A08 = jNanoTime;
                    }
                }
            } else {
                c133536Pe = c132296Ki.A0L;
                AbstractC116205dI.A01(c133536Pe);
                C133546Pf c133546Pf2 = c133536Pe.A05;
                if (jNanoTime - c133536Pe.A03 >= c133536Pe.A04) {
                }
                if (c132296Ki.A0O) {
                    AbstractC116205dI.A01(c132296Ki.A0K);
                    long jIntValue2 = (((Integer) method.invoke(r0, null)).intValue() * 1000) - c132296Ki.A05;
                    c132296Ki.A0C = jIntValue2;
                    jMax = Math.max(jIntValue2, 0L);
                    c132296Ki.A0C = jMax;
                    if (jMax > 5000000) {
                    }
                    c132296Ki.A08 = jNanoTime;
                }
            }
        }
        long jNanoTime2 = System.nanoTime() / 1000;
        C133536Pe c133536Pe2 = c132296Ki.A0L;
        AbstractC116205dI.A01(c133536Pe2);
        if (c133536Pe2.A00 == 2) {
            z2 = true;
            C133546Pf c133546Pf3 = c133536Pe2.A05;
            jA00 = ((c133546Pf3.A00 * 1000000) / c132296Ki.A03) + Util.A08(c132296Ki.A00, jNanoTime2 - (c133546Pf3.A03.nanoTime / 1000));
        } else {
            z2 = false;
            jA00 = c132296Ki.A04 == 0 ? (C132296Ki.A00(c132296Ki) * 1000000) / c132296Ki.A03 : Util.A08(c132296Ki.A00, c132296Ki.A0H + jNanoTime2);
            if (!z) {
                jA00 = Math.max(0L, jA00 - c132296Ki.A0C);
            }
        }
        if (c132296Ki.A0P != z2) {
            c132296Ki.A0E = c132296Ki.A0B;
            c132296Ki.A0D = c132296Ki.A0A;
        }
        long j9 = jNanoTime2 - c132296Ki.A0E;
        if (j9 < 1000000) {
            long jA082 = c132296Ki.A0D + Util.A08(c132296Ki.A00, j9);
            long j10 = (j9 * 1000) / 1000000;
            jA00 = ((jA00 * j10) + ((1000 - j10) * jA082)) / 1000;
        }
        if (!c132296Ki.A0Q && jA00 > c132296Ki.A0A) {
            c132296Ki.A0Q = true;
            System.currentTimeMillis();
            InterfaceC164897mw interfaceC164897mw = ((C132286Kh) c132296Ki.A0S).A00.A08;
            if (interfaceC164897mw != null) {
                interfaceC164897mw.CLB();
            }
        }
        c132296Ki.A0B = jNanoTime2;
        c132296Ki.A0A = jA00;
        c132296Ki.A0P = z2;
        long jMin = Math.min(jA00, (A00(this) * 1000000) / this.A0A.A06);
        while (true) {
            arrayDeque = this.A0d;
            if (arrayDeque.isEmpty() || jMin < ((C132366Kp) arrayDeque.getFirst()).A00) {
                break;
            }
            this.A0B = (C132366Kp) arrayDeque.remove();
        }
        C132366Kp c132366Kp = this.A0B;
        long j11 = jMin - c132366Kp.A00;
        if (c132366Kp.A02.equals(C6K1.A03)) {
            jA08 = c132366Kp.A01 + j11;
        } else if (arrayDeque.isEmpty()) {
            C132256Kd c132256Kd = ((C132226Ka) this.A0a).A01;
            if (c132256Kd.A03 >= OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED) {
                long j12 = c132256Kd.A02;
                AbstractC116205dI.A01(c132256Kd.A06);
                long j13 = j12 - ((r0.A00 * r0.A0G) * 2);
                int i5 = c132256Kd.A05.A03;
                int i6 = c132256Kd.A04.A03;
                if (i5 == i6) {
                    j = c132256Kd.A03;
                } else {
                    j13 *= i5;
                    j = c132256Kd.A03 * i6;
                }
                jA0F = Util.A0F(RoundingMode.DOWN, j11, j13, j);
            } else {
                jA0F = (long) (c132256Kd.A01 * j11);
            }
            jA08 = this.A0B.A01 + jA0F;
        } else {
            C132366Kp c132366Kp2 = (C132366Kp) arrayDeque.getFirst();
            jA08 = c132366Kp2.A01 - Util.A08(this.A0B.A02.A01, c132366Kp2.A00 - jMin);
        }
        return jA08 + ((((C132226Ka) this.A0a).A00.A04 * 1000000) / this.A0A.A06);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d A[RETURN] */
    @Override // p000X.InterfaceC56025RuW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int Apa(C132756Mc c132756Mc) {
        if ("audio/raw".equals(c132756Mc.A0b)) {
            int i = c132756Mc.A0H;
            if (Util.A0S(i)) {
                return i != 2 ? 1 : 2;
            }
            AbstractC116545dq.A04("DefaultAudioSink", AbstractC10760Rg.A0V("Invalid PCM encoding: ", i));
            return 0;
        }
        if (this.A0e.A00(c132756Mc) == null) {
            return 0;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0364 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01c0  */
    @Override // p000X.InterfaceC56025RuW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BPz(ByteBuffer byteBuffer, int i, long j) throws Exception {
        boolean z;
        boolean z2;
        int minBufferSize;
        AudioTrack audioTrackA01;
        C6M5 c6m5;
        boolean z3;
        int i2;
        int i3;
        int i4;
        int i5;
        InterfaceC164897mw interfaceC164897mw;
        ByteBuffer byteBuffer2 = this.A0U;
        if (byteBuffer2 != null) {
            z = byteBuffer == byteBuffer2;
        }
        AbstractC116205dI.A05(z);
        if (this.A0R == null) {
            if (this.A05 != null) {
                try {
                    C6JR c6jr = this.A0b;
                    synchronized (c6jr) {
                        try {
                            z2 = c6jr.A00;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (z2) {
                        if (this.A0C) {
                            try {
                                C133496Pa c133496Pa = this.A0A;
                                if (c133496Pa == null) {
                                    AbstractC116205dI.A01(c133496Pa);
                                    throw C0RU.createAndThrow();
                                }
                                audioTrackA01 = A01(c133496Pa);
                            } catch (C52310PkP e) {
                                if (AbstractC116625dy.A02(EnumC116615dx.A1n)) {
                                    C133496Pa c133496Pa2 = this.A0A;
                                    minBufferSize = AudioTrack.getMinBufferSize(c133496Pa2.A06, c133496Pa2.A02, c133496Pa2.A03);
                                    if (minBufferSize == -2) {
                                        AbstractC116205dI.A06(false);
                                        throw C0RU.createAndThrow();
                                    }
                                } else {
                                    minBufferSize = 1000000;
                                }
                                C133496Pa c133496Pa3 = this.A0A;
                                if (c133496Pa3.A00 <= minBufferSize) {
                                    throw e;
                                }
                                C133496Pa c133496Pa4 = new C133496Pa(c133496Pa3.A07, c133496Pa3.A09, c133496Pa3.A01, c133496Pa3.A04, c133496Pa3.A05, c133496Pa3.A06, c133496Pa3.A02, c133496Pa3.A03, minBufferSize, c133496Pa3.A08);
                                try {
                                    audioTrackA01 = A01(c133496Pa4);
                                    this.A0A = c133496Pa4;
                                } catch (C52310PkP e2) {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e, e2);
                                    throw e;
                                }
                            }
                        } else {
                            audioTrackA01 = A01(this.A0A);
                        }
                        this.A05 = audioTrackA01;
                        int i6 = Util.A00;
                        if (i6 >= 29) {
                            if (audioTrackA01.isOffloadedPlayback()) {
                                A07(this.A05);
                                AudioTrack audioTrack = this.A05;
                                C132756Mc c132756Mc = this.A0A.A07;
                                audioTrack.setOffloadDelayPadding(c132756Mc.A0B, c132756Mc.A0C);
                            }
                            if (i6 >= 31 && (c6m5 = this.A07) != null) {
                                AbstractC133526Pd.A00(this.A05, c6m5);
                            }
                        }
                        this.A01 = this.A05.getAudioSessionId();
                        C132296Ki c132296Ki = this.A0c;
                        AudioTrack audioTrack2 = this.A05;
                        C133496Pa c133496Pa5 = this.A0A;
                        c132296Ki.A01(audioTrack2, c133496Pa5.A03, c133496Pa5.A05, c133496Pa5.A00);
                        AudioTrack audioTrack3 = this.A05;
                        if (audioTrack3 != null) {
                            audioTrack3.setVolume(this.A00);
                        }
                        C155717Os c155717Os = this.A09;
                        if (c155717Os != null) {
                            this.A05.setPreferredDevice(c155717Os.A00);
                        }
                        this.A0E = true;
                        InterfaceC164897mw interfaceC164897mw2 = this.A08;
                        if (interfaceC164897mw2 != null) {
                            interfaceC164897mw2.BqO(new C133556Pg());
                        }
                        this.A0h.A00 = null;
                        if (this.A0E) {
                            this.A0M = Math.max(0L, j);
                            this.A0F = false;
                            this.A0E = false;
                            A05(j);
                            if (this.A0D) {
                                ChI();
                            }
                        }
                        C132296Ki c132296Ki2 = this.A0c;
                        long jA00 = A00(this);
                        AudioTrack audioTrack4 = c132296Ki2.A0K;
                        AbstractC116205dI.A01(audioTrack4);
                        int playState = audioTrack4.getPlayState();
                        z3 = c132296Ki2.A0N;
                        boolean z4 = jA00 > C132296Ki.A00(c132296Ki2);
                        c132296Ki2.A0N = z4;
                        if (z3 && !z4 && playState != 1 && (interfaceC164897mw = ((C132286Kh) c132296Ki2.A0S).A00.A08) != null) {
                            SystemClock.elapsedRealtime();
                            interfaceC164897mw.Cc0();
                        }
                        if (this.A0U == null) {
                            AbstractC116205dI.A05(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
                            if (byteBuffer.hasRemaining()) {
                                C133496Pa c133496Pa6 = this.A0A;
                                if (c133496Pa6.A04 != 0 && this.A0K == 0) {
                                    int i7 = c133496Pa6.A03;
                                    int iA00 = 1024;
                                    switch (i7) {
                                        case 5:
                                        case 6:
                                        case 18:
                                            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                                                iA00 = QDG.A01[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
                                            } else {
                                                iA00 = 1536;
                                            }
                                            this.A0K = iA00;
                                            if (iA00 == 0) {
                                                return true;
                                            }
                                            break;
                                        case 7:
                                        case 8:
                                            if (byteBuffer.getInt(0) != -233094848 && byteBuffer.getInt(0) != -398277519) {
                                                if (byteBuffer.getInt(0) == 622876772) {
                                                    iA00 = 4096;
                                                } else {
                                                    int iPosition = byteBuffer.position();
                                                    byte b = byteBuffer.get(iPosition);
                                                    if (b != -2) {
                                                        if (b == -1) {
                                                            i2 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                                                            i5 = iPosition + 7;
                                                        } else if (b != 31) {
                                                            i2 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                                                            i3 = iPosition + 5;
                                                        } else {
                                                            i2 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                                                            i5 = iPosition + 6;
                                                        }
                                                        i4 = byteBuffer.get(i5) & 60;
                                                        iA00 = (((i4 >> 2) | i2) + 1) * 32;
                                                    } else {
                                                        i2 = (byteBuffer.get(iPosition + 5) & 1) << 6;
                                                        i3 = iPosition + 4;
                                                    }
                                                    i4 = byteBuffer.get(i3) & 252;
                                                    iA00 = (((i4 >> 2) | i2) + 1) * 32;
                                                }
                                            }
                                            this.A0K = iA00;
                                            if (iA00 == 0) {
                                            }
                                            break;
                                        case 9:
                                            int iReverseBytes = byteBuffer.getInt(byteBuffer.position());
                                            if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                                iReverseBytes = Integer.reverseBytes(iReverseBytes);
                                            }
                                            iA00 = AbstractC52902PvQ.A00(iReverseBytes);
                                            if (iA00 == -1) {
                                                throw new IllegalArgumentException();
                                            }
                                            this.A0K = iA00;
                                            if (iA00 == 0) {
                                            }
                                            break;
                                        case 10:
                                        case 16:
                                            this.A0K = iA00;
                                            if (iA00 == 0) {
                                            }
                                            break;
                                        case 11:
                                        case 12:
                                            iA00 = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                                            this.A0K = iA00;
                                            if (iA00 == 0) {
                                            }
                                            break;
                                        case 13:
                                        case 19:
                                        default:
                                            throw C18O.A0V("Unexpected audio encoding: ", i7);
                                        case 14:
                                            int iPosition2 = byteBuffer.position();
                                            int iLimit = byteBuffer.limit() - 10;
                                            int i8 = iPosition2;
                                            while (true) {
                                                if (i8 <= iLimit) {
                                                    int iReverseBytes2 = byteBuffer.getInt(i8 + 4);
                                                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                                        iReverseBytes2 = Integer.reverseBytes(iReverseBytes2);
                                                    }
                                                    if ((iReverseBytes2 & (-2)) == -126718022) {
                                                        int i9 = i8 - iPosition2;
                                                        if (i9 != -1) {
                                                            iA00 = (40 << ((byteBuffer.get((byteBuffer.position() + i9) + (AnonymousClass001.A1P(byteBuffer.get((byteBuffer.position() + i9) + 7) & 255, 187) ? 9 : 8)) >> 4) & 7)) * 16;
                                                        }
                                                    } else {
                                                        i8++;
                                                    }
                                                }
                                            }
                                            iA00 = 0;
                                            this.A0K = iA00;
                                            if (iA00 == 0) {
                                            }
                                            break;
                                        case 15:
                                            iA00 = 512;
                                            this.A0K = iA00;
                                            if (iA00 == 0) {
                                            }
                                            break;
                                        case 17:
                                            iA00 = AbstractC54025QmU.A00(byteBuffer);
                                            this.A0K = iA00;
                                            if (iA00 == 0) {
                                            }
                                            break;
                                        case 20:
                                            iA00 = (int) ((QSa.A00(byteBuffer.get(0), byteBuffer.limit() > 1 ? byteBuffer.get(1) : (byte) 0) * 48000) / 1000000);
                                            this.A0K = iA00;
                                            if (iA00 == 0) {
                                            }
                                            break;
                                    }
                                }
                                if (this.A0S != null) {
                                    if (A0A()) {
                                        A05(j);
                                        this.A0S = null;
                                    }
                                }
                                long j2 = this.A0M + ((((this.A0A.A04 == 0 ? this.A04 / r12.A01 : this.A03) - this.A0j.A02) * 1000000) / r12.A07.A0L);
                                if (!this.A0F) {
                                    if (Math.abs(j2 - j) > CardDataLogger.RECORD_ID) {
                                        InterfaceC164897mw interfaceC164897mw3 = this.A08;
                                        if (interfaceC164897mw3 != null) {
                                            interfaceC164897mw3.BqL(new MMF(j, j2));
                                        }
                                        this.A0F = true;
                                    }
                                    if (this.A0A.A04 != 0) {
                                        this.A04 += byteBuffer.remaining();
                                    } else {
                                        this.A03 += this.A0K * i;
                                    }
                                    this.A0U = byteBuffer;
                                    this.A0L = i;
                                }
                                if (A0A()) {
                                    long j3 = j - j2;
                                    this.A0M += j3;
                                    this.A0F = false;
                                    A05(j);
                                    InterfaceC164897mw interfaceC164897mw4 = this.A08;
                                    if (interfaceC164897mw4 != null && j3 != 0) {
                                        interfaceC164897mw4.CLD();
                                    }
                                    if (this.A0A.A04 != 0) {
                                    }
                                    this.A0U = byteBuffer;
                                    this.A0L = i;
                                }
                            }
                            return true;
                        }
                        A06(j);
                        if (this.A0U.hasRemaining()) {
                            this.A0U = null;
                            this.A0L = 0;
                            return true;
                        }
                        long jA002 = A00(this);
                        long j4 = c132296Ki2.A07;
                        if (j4 != -9223372036854775807L && jA002 > 0 && SystemClock.elapsedRealtime() - j4 >= 200) {
                            AbstractC116545dq.A04("DefaultAudioSink", "Resetting stalled audio track");
                            flush();
                            return true;
                        }
                    }
                } catch (C52310PkP e3) {
                    if (e3.isRecoverable) {
                        throw e3;
                    }
                    this.A0h.A00(e3);
                    return false;
                }
            } else {
                this.A0h.A00 = null;
                if (this.A0E) {
                }
                C132296Ki c132296Ki22 = this.A0c;
                long jA003 = A00(this);
                AudioTrack audioTrack42 = c132296Ki22.A0K;
                AbstractC116205dI.A01(audioTrack42);
                int playState2 = audioTrack42.getPlayState();
                z3 = c132296Ki22.A0N;
                if (jA003 > C132296Ki.A00(c132296Ki22)) {
                }
                c132296Ki22.A0N = z4;
                if (z3) {
                    SystemClock.elapsedRealtime();
                    interfaceC164897mw.Cc0();
                }
                if (this.A0U == null) {
                }
                A06(j);
                if (this.A0U.hasRemaining()) {
                }
            }
        } else if (A0A()) {
            C133496Pa c133496Pa7 = this.A0R;
            C133496Pa c133496Pa8 = this.A0A;
            if (c133496Pa8.A04 == c133496Pa7.A04 && c133496Pa8.A03 == c133496Pa7.A03 && c133496Pa8.A06 == c133496Pa7.A06 && c133496Pa8.A02 == c133496Pa7.A02 && c133496Pa8.A05 == c133496Pa7.A05) {
                this.A0A = c133496Pa7;
                this.A0R = null;
                AudioTrack audioTrack5 = this.A05;
                if (Util.A00 >= 29 && audioTrack5.isOffloadedPlayback()) {
                    if (this.A05.getPlayState() == 3) {
                        this.A05.setOffloadEndOfStream();
                    }
                    AudioTrack audioTrack6 = this.A05;
                    C132756Mc c132756Mc2 = this.A0A.A07;
                    audioTrack6.setOffloadDelayPadding(c132756Mc2.A0B, c132756Mc2.A0C);
                    this.A0Y = true;
                }
            } else {
                A03();
                if (!BRg()) {
                    flush();
                }
            }
            A05(j);
            if (this.A05 != null) {
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC56025RuW
    public boolean BRg() {
        if (this.A05 != null) {
            return A00(this) > C132296Ki.A00(this.A0c);
        }
        return false;
    }

    @Override // p000X.InterfaceC56025RuW
    public boolean BX2() {
        if (this.A05 != null) {
            return this.A0X && !BRg();
        }
        return true;
    }

    @Override // p000X.InterfaceC56025RuW
    public void ChI() throws IllegalStateException {
        this.A0D = true;
        AudioTrack audioTrack = this.A05;
        if (audioTrack != null) {
            C133536Pe c133536Pe = this.A0c.A0L;
            if (c133536Pe == null) {
                AbstractC116205dI.A01(c133536Pe);
                throw C0RU.createAndThrow();
            }
            c133536Pe.A00();
            audioTrack.play();
        }
    }

    @Override // p000X.InterfaceC56025RuW
    public void ChW() throws IllegalStateException {
        if (this.A0X || this.A05 == null || !A0A()) {
            return;
        }
        A03();
        this.A0X = true;
    }

    @Override // p000X.InterfaceC56025RuW
    public void CwM(C132346Kn c132346Kn) throws IllegalStateException {
        if (this.A0P.equals(c132346Kn)) {
            return;
        }
        this.A0P = c132346Kn;
        if (this.A0G) {
            return;
        }
        flush();
    }

    @Override // p000X.InterfaceC56025RuW
    public void CwU(int i) throws IllegalStateException {
        if (this.A01 != i) {
            this.A01 = i;
            this.A0W = AnonymousClass001.A1N(i);
            flush();
        }
    }

    @Override // p000X.InterfaceC56025RuW
    public void CwW(C132356Ko c132356Ko) {
        if (this.A06.equals(c132356Ko)) {
            return;
        }
        this.A06 = c132356Ko;
    }

    @Override // p000X.InterfaceC56025RuW
    public void D2u(C6K1 c6k1) {
        C6K1 c6k12 = C6K1.A03;
        A08(new C6K1(Math.max(0.1f, Math.min(c6k1.A01, 8.0f)), Math.max(0.1f, Math.min(c6k1.A00, 8.0f))), this, A02(this).A03);
    }

    @Override // p000X.InterfaceC56025RuW
    public void D3I(AudioDeviceInfo audioDeviceInfo) {
        C155717Os c155717Os;
        if (audioDeviceInfo == null) {
            c155717Os = null;
        } else {
            c155717Os = new C155717Os();
            c155717Os.A00 = audioDeviceInfo;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        this.A09 = c155717Os;
        AudioTrack audioTrack = this.A05;
        if (audioTrack != null) {
            audioTrack.setPreferredDevice(c155717Os == null ? null : c155717Os.A00);
        }
    }

    @Override // p000X.InterfaceC56025RuW
    public void D6l(float f) {
        if (this.A00 != f) {
            this.A00 = f;
            AudioTrack audioTrack = this.A05;
            if (audioTrack != null) {
                audioTrack.setVolume(f);
            }
        }
    }

    @Override // p000X.InterfaceC56025RuW
    public boolean DEJ(int i, int i2) {
        if (!Util.A0S(i2)) {
            C6KY c6ky = this.A0e;
            if (Arrays.binarySearch(c6ky.A01, i2) < 0) {
                return false;
            }
            if (i != -1 && i > c6ky.A00) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.InterfaceC56025RuW
    public void flush() throws IllegalStateException {
        if (this.A05 != null) {
            A04();
            C132296Ki c132296Ki = this.A0c;
            AudioTrack audioTrack = c132296Ki.A0K;
            if (audioTrack == null) {
                AbstractC116205dI.A01(audioTrack);
                throw C0RU.createAndThrow();
            }
            if (audioTrack.getPlayState() == 3) {
                this.A05.pause();
            }
            AudioTrack audioTrack2 = this.A05;
            if (Util.A00 >= 29 && audioTrack2.isOffloadedPlayback()) {
                QPR qpr = this.A0T;
                AbstractC116205dI.A01(qpr);
                qpr.A01(this.A05);
            }
            final C133556Pg c133556Pg = new C133556Pg();
            C133496Pa c133496Pa = this.A0R;
            if (c133496Pa != null) {
                this.A0A = c133496Pa;
                this.A0R = null;
            }
            c132296Ki.A0H = 0L;
            c132296Ki.A04 = 0;
            c132296Ki.A02 = 0;
            c132296Ki.A09 = 0L;
            c132296Ki.A0B = 0L;
            c132296Ki.A0E = 0L;
            c132296Ki.A0Q = false;
            c132296Ki.A0K = null;
            c132296Ki.A0L = null;
            final AudioTrack audioTrack3 = this.A05;
            final C6JR c6jr = this.A0b;
            final InterfaceC164897mw interfaceC164897mw = this.A08;
            c6jr.A02();
            final Handler handler = new Handler(Looper.myLooper());
            synchronized (A0p) {
                ExecutorService executorServiceNewSingleThreadExecutor = A0n;
                if (executorServiceNewSingleThreadExecutor == null) {
                    executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC51032Oiq("ExoPlayer:AudioTrackReleaseThread", 0));
                    A0n = executorServiceNewSingleThreadExecutor;
                }
                A0m++;
                executorServiceNewSingleThreadExecutor.execute(new Runnable() { // from class: X.6Pn
                    public static final String __redex_internal_original_name = "DefaultAudioSink$$ExternalSyntheticLambda0";

                    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
                        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:28:0x006b
                        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
                        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
                        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
                        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
                        */
                    @Override // java.lang.Runnable
                    public final void run() {
                        /*
                            r7 = this;
                            android.media.AudioTrack r0 = r1
                            X.7mw r6 = r5
                            android.os.Handler r5 = r2
                            X.6Pg r4 = r4
                            X.6JR r1 = r3
                            r3 = 0
                            r0.flush()     // Catch: java.lang.Throwable -> L43
                            r0.release()     // Catch: java.lang.Throwable -> L43
                            if (r6 == 0) goto L29
                            android.os.Looper r0 = r5.getLooper()
                            java.lang.Thread r0 = r0.getThread()
                            boolean r0 = r0.isAlive()
                            if (r0 == 0) goto L29
                            X.6Pp r0 = new X.6Pp
                            r0.<init>()
                            r5.post(r0)
                        L29:
                            r1.A03()
                            java.lang.Object r1 = androidx.media3.exoplayer.audio.DefaultAudioSink.A0p
                            monitor-enter(r1)
                            int r0 = androidx.media3.exoplayer.audio.DefaultAudioSink.A0m     // Catch: java.lang.Throwable -> L40
                            int r0 = r0 + (-1)
                            androidx.media3.exoplayer.audio.DefaultAudioSink.A0m = r0     // Catch: java.lang.Throwable -> L40
                            if (r0 != 0) goto L3e
                            java.util.concurrent.ExecutorService r0 = androidx.media3.exoplayer.audio.DefaultAudioSink.A0n     // Catch: java.lang.Throwable -> L40
                            r0.shutdown()     // Catch: java.lang.Throwable -> L40
                            androidx.media3.exoplayer.audio.DefaultAudioSink.A0n = r3     // Catch: java.lang.Throwable -> L40
                        L3e:
                            monitor-exit(r1)     // Catch: java.lang.Throwable -> L40
                            return
                        L40:
                            r2 = move-exception
                            monitor-exit(r1)     // Catch: java.lang.Throwable -> L40
                            throw r2
                        L43:
                            r2 = move-exception
                            if (r6 == 0) goto L5c
                            android.os.Looper r0 = r5.getLooper()
                            java.lang.Thread r0 = r0.getThread()
                            boolean r0 = r0.isAlive()
                            if (r0 == 0) goto L5c
                            X.6Pp r0 = new X.6Pp
                            r0.<init>()
                            r5.post(r0)
                        L5c:
                            r1.A03()
                            java.lang.Object r1 = androidx.media3.exoplayer.audio.DefaultAudioSink.A0p
                            monitor-enter(r1)
                            int r0 = androidx.media3.exoplayer.audio.DefaultAudioSink.A0m     // Catch: java.lang.Throwable -> L6b
                            int r0 = r0 + (-1)
                            androidx.media3.exoplayer.audio.DefaultAudioSink.A0m = r0     // Catch: java.lang.Throwable -> L6b
                            if (r0 != 0) goto L74
                            goto L6d
                        L6b:
                            r2 = move-exception
                            goto L74
                        L6d:
                            java.util.concurrent.ExecutorService r0 = androidx.media3.exoplayer.audio.DefaultAudioSink.A0n     // Catch: java.lang.Throwable -> L6b
                            r0.shutdown()     // Catch: java.lang.Throwable -> L6b
                            androidx.media3.exoplayer.audio.DefaultAudioSink.A0n = r3     // Catch: java.lang.Throwable -> L6b
                        L74:
                            monitor-exit(r1)     // Catch: java.lang.Throwable -> L6b
                            throw r2
                        */
                        throw new UnsupportedOperationException("Method not decompiled: p000X.RunnableC133626Pn.run():void");
                    }
                });
            }
            this.A05 = null;
        }
        this.A0i.A00 = null;
        this.A0h.A00 = null;
    }

    @Override // p000X.InterfaceC56025RuW
    public void pause() throws IllegalStateException {
        this.A0D = false;
        AudioTrack audioTrack = this.A05;
        if (audioTrack != null) {
            C132296Ki c132296Ki = this.A0c;
            c132296Ki.A0H = 0L;
            c132296Ki.A04 = 0;
            c132296Ki.A02 = 0;
            c132296Ki.A09 = 0L;
            c132296Ki.A0B = 0L;
            c132296Ki.A0E = 0L;
            c132296Ki.A0Q = false;
            if (c132296Ki.A0J == -9223372036854775807L) {
                C133536Pe c133536Pe = c132296Ki.A0L;
                if (c133536Pe == null) {
                    AbstractC116205dI.A01(c133536Pe);
                    throw C0RU.createAndThrow();
                }
                c133536Pe.A00();
                audioTrack.pause();
            }
        }
    }

    @Override // p000X.InterfaceC56025RuW
    public void reset() throws IllegalStateException {
        flush();
        for (C6KZ c6kz : this.A0l) {
            c6kz.reset();
        }
        for (C6KZ c6kz2 : this.A0k) {
            c6kz2.reset();
        }
        this.A0D = false;
    }
}
