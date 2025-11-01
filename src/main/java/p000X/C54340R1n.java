package p000X;

import android.os.Handler;
import android.os.SystemClock;
import com.facebook.cameracore.audiograph.AudioPipelineImpl;
import com.facebook.cameracore.mediapipeline.services.audio.implementation.AudioPlatformComponentHostImpl;
import com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioPlatformComponentHost;
import com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioRenderCallback;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;

/* renamed from: X.R1n, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54340R1n implements InterfaceC22210Ahn {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public InterfaceC55621Rlj A04;
    public InterfaceC21926Ack A05;
    public C53937QjI A06;
    public QEB A07;
    public InterfaceC56158Rwx A08;
    public C8E3 A09;
    public WeakReference A0A;
    public WeakHashMap A0B;
    public boolean A0C;
    public boolean A0D;
    public byte[] A0E;
    public byte[] A0F;
    public volatile Handler A0G;
    public volatile C209519xh A0H;
    public volatile C209319xM A0I;
    public volatile AudioRenderCallback A0J;
    public volatile C8EK A0K;
    public volatile C9Y0 A0L;

    public static long A00(int i, int i2, int i3, int i4) {
        if (i4 <= 0 || i <= 0 || i2 <= 0 || i3 <= 0) {
            return 0L;
        }
        return (((i4 / A5R.A00(i2)) / i3) * 1000000) / i;
    }

    public static void A01(C54340R1n c54340R1n) {
        if (c54340R1n.A00 <= 0) {
            C9Y0 c9y0 = c54340R1n.A0L;
            if (c9y0 == null) {
                C8EK c8ek = c54340R1n.A0K;
                if (c8ek != null) {
                    c8ek.A01(new C51782P2n("Presentation Time Strategy not set"));
                    return;
                }
                return;
            }
            int iOrdinal = c9y0.ordinal();
            if (iOrdinal == 0 || iOrdinal == 2) {
                c54340R1n.A00 = 0L;
                c54340R1n.A0D = true;
            } else if (iOrdinal == 1) {
                c54340R1n.A00 = AbstractC93734aB.A07(AwakeTimeSinceBootClock.INSTANCE.nowNanos());
                c54340R1n.A0D = false;
            }
        }
    }

    public static void A02(C54340R1n c54340R1n) {
        C209519xh c209519xh = c54340R1n.A0H;
        if (c209519xh == null || c54340R1n.A03 <= 0) {
            return;
        }
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() - c54340R1n.A03;
        c209519xh.A0F += jElapsedRealtimeNanos;
        if (jElapsedRealtimeNanos > c209519xh.A0N) {
            c209519xh.A05++;
        }
    }

    public static void A03(C54340R1n c54340R1n, long j, long j2) {
        if (c54340R1n.A0D) {
            j -= c54340R1n.A01;
        }
        long millis = TimeUnit.MICROSECONDS.toMillis(Math.abs(j - j2));
        boolean zA1T = C18O.A1T((millis > 500L ? 1 : (millis == 500L ? 0 : -1)));
        C209519xh c209519xh = c54340R1n.A0H;
        if (c209519xh != null) {
            c209519xh.A0B++;
            c209519xh.A0G += millis;
            if (zA1T) {
                c209519xh.A06++;
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.R1n) */
    public static synchronized boolean A04(C54340R1n c54340R1n) {
        AudioPlatformComponentHost audioPlatformComponentHostAa6;
        synchronized (c54340R1n) {
            InterfaceC55641Rm4 interfaceC55641Rm4 = (InterfaceC55641Rm4) c54340R1n.A0A.get();
            if (interfaceC55641Rm4 != null && (audioPlatformComponentHostAa6 = interfaceC55641Rm4.Aa6()) != null) {
                WeakHashMap weakHashMap = c54340R1n.A0B;
                Boolean bool = (Boolean) weakHashMap.get(audioPlatformComponentHostAa6);
                if (bool == null || !bool.booleanValue()) {
                    audioPlatformComponentHostAa6.startRecording(false);
                    weakHashMap.put(audioPlatformComponentHostAa6, Boolean.TRUE);
                    return true;
                }
            }
            return false;
        }
    }

    @Override // p000X.InterfaceC22210Ahn
    public void A7C(Handler handler, C209519xh c209519xh, C207829td c207829td, InterfaceC55800Rpu interfaceC55800Rpu, C8EK c8ek) {
        this.A0K = c8ek;
        c8ek.A00 = this.A04;
        if (c209519xh != null) {
            c209519xh.A01();
        }
        this.A0H = c209519xh;
        if (c207829td != null) {
            C209319xM c209319xM = new C209319xM(c207829td);
            c209319xM.A00();
            this.A0I = c209319xM;
        }
        if (this.A0L == null) {
            interfaceC55800Rpu.C3H(new C51782P2n("Presentation Time Strategy not set"));
            return;
        }
        this.A00 = 0L;
        this.A03 = 0L;
        this.A01 = -1L;
        this.A02 = -1L;
        this.A0J = new C51704OyX(this);
        C53937QjI c53937QjI = this.A06;
        AudioPipelineImpl audioPipelineImpl = c53937QjI.A03;
        boolean zIsSubgraphInserted = audioPipelineImpl != null ? audioPipelineImpl.isSubgraphInserted() : false;
        this.A0C = zIsSubgraphInserted;
        if (!zIsSubgraphInserted) {
            A04(this);
        }
        QEB qeb = this.A07;
        AbstractC50863Ofy.A1K(c53937QjI.A0G, "a");
        if (c53937QjI.A09.post(new RUY(handler, c53937QjI, qeb, interfaceC55800Rpu))) {
            return;
        }
        handler.post(new RunnableC54839RPq(c53937QjI, interfaceC55800Rpu));
    }

    @Override // p000X.InterfaceC22210Ahn
    public Map Aio() {
        return this.A06.A04();
    }

    @Override // p000X.InterfaceC22210Ahn
    public void CiV(Handler handler, Handler handler2, A54 a54, InterfaceC55800Rpu interfaceC55800Rpu) {
        this.A0G = handler;
        this.A0L = a54.A06;
        this.A06.A06(new R5Y(handler, handler2, a54, this, interfaceC55800Rpu), handler2);
    }

    @Override // p000X.InterfaceC22210Ahn
    public void CpM(InterfaceC55800Rpu interfaceC55800Rpu, Handler handler) {
        AudioPlatformComponentHost audioPlatformComponentHostAa6;
        this.A0K = null;
        C209319xM c209319xM = this.A0I;
        if (c209319xM != null) {
            C207829td c207829td = c209319xM.A02;
            c207829td.A03 = 0;
            C207819tc c207819tc = c209319xM.A00;
            c207829td.A03 = c207819tc.A02;
            c207829td.A00 = 0;
            c207829td.A00 = c207819tc.A01;
        }
        this.A0H = null;
        this.A0I = null;
        if (!this.A0C) {
            synchronized (this) {
                InterfaceC55641Rm4 interfaceC55641Rm4 = (InterfaceC55641Rm4) this.A0A.get();
                if (interfaceC55641Rm4 != null && (audioPlatformComponentHostAa6 = interfaceC55641Rm4.Aa6()) != null) {
                    audioPlatformComponentHostAa6.stopRecording();
                    ((AudioPlatformComponentHostImpl) audioPlatformComponentHostAa6).mRenderCallback = null;
                }
            }
        }
        C53937QjI c53937QjI = this.A06;
        AbstractC50863Ofy.A1K(c53937QjI.A0G, "rO");
        if (!c53937QjI.A09.post(new RT1(handler, c53937QjI, interfaceC55800Rpu))) {
            handler.post(new RunnableC54840RPr(c53937QjI, interfaceC55800Rpu));
        }
        this.A0J = null;
    }

    @Override // p000X.InterfaceC22210Ahn
    public void release() {
        this.A0G = null;
        this.A0L = null;
        this.A0B.clear();
    }
}
