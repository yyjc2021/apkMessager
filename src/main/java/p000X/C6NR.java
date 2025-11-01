package p000X;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.video.DummySurface;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import org.webrtc.legacy.MediaCodecVideoDecoder;

/* renamed from: X.6NR, reason: invalid class name */
/* loaded from: classes4.dex */
public class C6NR extends AbstractC51152Ol3 {
    public static boolean A0u;
    public static boolean A0v;
    public static final int[] A0w = {1920, 1600, 1440, 1280, AppLinksTransportProvider.DATAX_OUTGOING_MTU, 854, HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT, 540, 480};
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public MediaFormat A0D;
    public Surface A0E;
    public Surface A0F;
    public C54275QzV A0G;
    public InterfaceC161827hk A0H;
    public Object A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public float A0P;
    public float A0Q;
    public int A0R;
    public int A0S;
    public int A0T;
    public int A0U;
    public int A0V;
    public int A0W;
    public long A0X;
    public long A0Y;
    public long A0Z;
    public long A0a;
    public long A0b;
    public C7BC A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public final long A0g;
    public final Context A0h;
    public final C6KT A0i;
    public final boolean A0j;
    public final boolean A0k;
    public final int A0l;
    public final int A0m;
    public final int A0n;
    public final C51159OlB A0o;
    public final C6KO A0p;
    public final C51160OlC A0q;
    public final C6KW A0r;
    public final long[] A0s;
    public final long[] A0t;

    public C6NR(Context context, Handler handler, C6N3 c6n3, C6KA c6ka, InterfaceC161257gp interfaceC161257gp, C6KE c6ke, C6K7 c6k7, C6K2 c6k2, int i, int i2, int i3, int i4, int i5, long j) {
        super(c6n3, c6ka, c6ke, c6k7, 2, i3, i4, true, true);
        this.A0M = true;
        this.A0J = true;
        boolean z = false;
        this.A0N = false;
        this.A0Y = -9223372036854775807L;
        this.A0L = false;
        this.A0e = false;
        this.A0k = AbstractC116625dy.A02(EnumC116615dx.A1w);
        this.A0e = AbstractC116625dy.A02(EnumC116615dx.A0v);
        this.A0g = j;
        this.A0l = i;
        this.A0m = i2;
        Context applicationContext = context.getApplicationContext();
        this.A0h = applicationContext;
        this.A0n = i5;
        this.A0q = new C51160OlC(context);
        C6KO c6ko = new C6KO(applicationContext);
        this.A0p = c6ko;
        this.A0i = new C6KT(handler, interfaceC161257gp);
        this.A0o = new C51159OlB(this, c6ko);
        if (Util.A00 == 29 && Util.A04.startsWith("Pixel ")) {
            z = true;
        }
        this.A0d = z;
        this.A0s = new long[10];
        this.A0t = new long[10];
        this.A0b = -9223372036854775807L;
        this.A0a = -9223372036854775807L;
        this.A0A = -9223372036854775807L;
        this.A0T = -1;
        this.A0S = -1;
        this.A0P = -1.0f;
        this.A0Q = -1.0f;
        this.A0W = 1;
        this.A07 = -1;
        this.A05 = -1;
        this.A00 = -1.0f;
        this.A06 = -1;
        this.A0r = new C6KW(handler, c6k2);
        this.A0j = AbstractC116625dy.A02(EnumC116615dx.A0K);
    }

    public static int A00(C132756Mc c132756Mc) {
        int i = c132756Mc.A0E;
        if (i == -1) {
            return A02(c132756Mc.A0b, c132756Mc.A0Q, c132756Mc.A0D);
        }
        List list = c132756Mc.A0c;
        int size = list.size();
        int length = 0;
        for (int i2 = 0; i2 < size; i2++) {
            length += ((byte[]) list.get(i2)).length;
        }
        return i + length;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A01(C132756Mc c132756Mc, C6KA c6ka, boolean z) {
        boolean zA09;
        int i;
        String str;
        String strA02;
        String str2 = c132756Mc.A0b;
        if (!AbstractC116985ea.A09(str2)) {
            return 0;
        }
        boolean z2 = c132756Mc.A0T != null;
        List listAis = c6ka.Ais(str2, z2, false);
        if (listAis.isEmpty() && z) {
            listAis = AnonymousClass001.A0t();
            String strA022 = C116805eG.A02(c132756Mc);
            if (strA022 != null) {
                List listAis2 = c6ka.Ais(strA022, false, false);
                if ("video/dolby-vision".equals(str2) && !listAis2.isEmpty()) {
                    listAis = listAis2;
                }
            }
        }
        if (z2 && listAis.isEmpty()) {
            return !c6ka.Ais(str2, false, false).isEmpty() ? 2 : 1;
        }
        if (listAis.isEmpty()) {
            return 129;
        }
        int i2 = c132756Mc.A07;
        if (i2 != 0 && i2 != 2) {
            return 130;
        }
        C116975eZ c116975eZ = (C116975eZ) listAis.get(0);
        String str3 = c132756Mc.A0W;
        if (str3 != null && (str = c116975eZ.A02) != null && (strA02 = AbstractC116985ea.A02(str3)) != null) {
            if (str.equals(strA02)) {
                zA09 = C116975eZ.A03(c132756Mc, c116975eZ, true);
            } else {
                C116975eZ.A01(c116975eZ, AbstractC10760Rg.A0x("codec.mime ", str3, ", ", strA02));
                zA09 = false;
            }
            if (zA09) {
            }
            return (zA09 ? 4 : 3) | (c116975eZ.A04 ? 16 : 8) | (c116975eZ.A08 ? 32 : 0);
        }
        zA09 = true;
        int i3 = c132756Mc.A0Q;
        if (i3 > 0 && (i = c132756Mc.A0D) > 0) {
            zA09 = c116975eZ.A09(i3, i, c132756Mc.A01);
        }
        return (zA09 ? 4 : 3) | (c116975eZ.A04 ? 16 : 8) | (c116975eZ.A08 ? 32 : 0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A02(String str, int i, int i2) {
        String str2;
        String str3;
        int i3;
        if (i != -1 && i2 != -1) {
            int i4 = 4;
            switch (str.hashCode()) {
                case -1664118616:
                    str2 = "video/3gpp";
                    if (str.equals(str2)) {
                        i3 = i * i2;
                        i4 = 2;
                        return (i3 * 3) / (i4 * 2);
                    }
                    break;
                case -1662541442:
                    str3 = "video/hevc";
                    if (str.equals(str3)) {
                        i3 = i * i2;
                        return (i3 * 3) / (i4 * 2);
                    }
                    break;
                case 1187890754:
                    str2 = "video/mp4v-es";
                    if (str.equals(str2)) {
                    }
                    break;
                case 1331836730:
                    if (str.equals("video/avc") && !"BRAVIA 4K 2015".equals(Util.A04)) {
                        i3 = (((i + 16) - 1) / 16) * (((i2 + 16) - 1) / 16) * 16 * 16;
                        i4 = 2;
                        return (i3 * 3) / (i4 * 2);
                    }
                    break;
                case 1599127256:
                    str2 = "video/x-vnd.on2.vp8";
                    if (str.equals(str2)) {
                    }
                    break;
                case 1599127257:
                    str3 = "video/x-vnd.on2.vp9";
                    if (str.equals(str3)) {
                    }
                    break;
            }
        }
        return -1;
    }

    private void A03() {
        InterfaceC165207nX interfaceC165207nX;
        this.A0O = false;
        if (!this.A0f || (interfaceC165207nX = ((AbstractC51152Ol3) this).A07) == null) {
            return;
        }
        this.A0G = new C54275QzV(interfaceC165207nX, this);
    }

    private void A04() {
        int i;
        int i2 = this.A0m;
        if (i2 > 0 && (i = this.A0R) > 0 && i >= i2) {
            this.A0r.A01(i, SystemClock.elapsedRealtime() - this.A0X);
        }
        this.A0R = 0;
        this.A0X = SystemClock.elapsedRealtime();
    }

    private void A05() {
        int i = this.A0T;
        if (i == -1 && this.A0S == -1) {
            return;
        }
        if (this.A07 == i && this.A05 == this.A0S && this.A06 == 0 && this.A00 == this.A0P) {
            return;
        }
        this.A0i.A02(new C6KV(i, this.A0S, this.A0P));
        this.A07 = this.A0T;
        this.A05 = this.A0S;
        this.A06 = 0;
        this.A00 = this.A0P;
    }

    private void A06() {
        C6P2 c6p2 = ((AbstractC51152Ol3) this).A05;
        long j = ((AbstractC51152Ol3) this).A02;
        int i = c6p2.A09;
        c6p2.A01 = i == 0 ? -1 : (int) (j / i);
    }

    private void A07(int i) {
        C6P2 c6p2 = ((AbstractC51152Ol3) this).A05;
        c6p2.A04 += i;
        int i2 = this.A02 + i;
        this.A02 = i2;
        int i3 = this.A0R + i;
        this.A0R = i3;
        c6p2.A07 = Math.max(i3, c6p2.A07);
        if (i2 < this.A0l || i2 <= 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.A0i.A00(i2, jElapsedRealtime - this.A08);
        this.A02 = 0;
        this.A08 = jElapsedRealtime;
    }

    private void A08(InterfaceC56015RuL interfaceC56015RuL, int i, long j, long j2) {
        C132756Mc c132756Mc = ((AbstractC51152Ol3) this).A04;
        MediaFormat mediaFormat = this.A0D;
        InterfaceC161827hk interfaceC161827hk = this.A0H;
        if (interfaceC161827hk != null) {
            interfaceC161827hk.Cda(mediaFormat, c132756Mc, j, j2);
        }
        AbstractC115865ce.A01("releaseOutputBuffer");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        interfaceC56015RuL.Cmu(i, j2);
        ((AbstractC51152Ol3) this).A02 += SystemClock.elapsedRealtime() - jElapsedRealtime;
        AbstractC115865ce.A00();
        ((AbstractC51152Ol3) this).A05.A09++;
        A04();
        this.A0B = SystemClock.elapsedRealtime() * 1000;
        A05();
        A14();
        A06();
    }

    private boolean A09() {
        int i = this.A0n;
        if (i > 0) {
            long j = this.A0Y;
            z = j == -9223372036854775807L || SystemClock.elapsedRealtime() - j <= ((long) i);
            if (j == -9223372036854775807L) {
                AbstractC116545dq.A04("MediaCodecVideoRenderer", "Render output failed");
                this.A0Y = SystemClock.elapsedRealtime();
            }
        }
        return z;
    }

    public static boolean A0A(C132756Mc c132756Mc, C132756Mc c132756Mc2, boolean z) {
        if (c132756Mc.A0b.equals(c132756Mc2.A0b) && c132756Mc.A0K == c132756Mc2.A0K) {
            return (z || (c132756Mc.A0Q == c132756Mc2.A0Q && c132756Mc.A0D == c132756Mc2.A0D)) && AbstractC57752iI.A00(c132756Mc.A0S, c132756Mc2.A0S);
        }
        return false;
    }

    private boolean A0B(C116975eZ c116975eZ) {
        if (!this.A0M || this.A0f || A0C(c116975eZ.A03)) {
            return false;
        }
        return !c116975eZ.A06 || DummySurface.A01();
    }

    public static boolean A0C(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (C6NR.class) {
            if (!A0v) {
                if ("dangal".equals(Util.A01)) {
                    A0u = true;
                }
                A0v = true;
            }
        }
        return A0u;
    }

    @Override // p000X.AbstractC50896Oga
    public void A0b() {
        this.A02 = 0;
        this.A03 = 0;
        this.A04 = 0;
        this.A08 = SystemClock.elapsedRealtime();
        this.A0B = SystemClock.elapsedRealtime() * 1000;
        if (this.A0k) {
            this.A0p.A04();
        }
    }

    @Override // p000X.AbstractC50896Oga
    public void A0c() {
        this.A0A = -9223372036854775807L;
        int i = this.A02;
        if (i > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.A0i.A00(i, jElapsedRealtime - this.A08);
            this.A02 = 0;
            this.A08 = jElapsedRealtime;
        }
        A04();
        if (this.A0k) {
            this.A0p.A05();
        }
    }

    @Override // p000X.AbstractC51152Ol3, p000X.AbstractC50896Oga
    public void A0e() {
        if (this.A0k) {
            try {
                super.A0e();
                Surface surface = this.A0E;
                if (surface != null) {
                    if (this.A0F == surface) {
                        this.A0F = null;
                    }
                    surface.release();
                    this.A0E = null;
                }
            } catch (Throwable th) {
                Surface surface2 = this.A0E;
                if (surface2 != null) {
                    if (this.A0F == surface2) {
                        this.A0F = null;
                    }
                    surface2.release();
                    this.A0E = null;
                }
                throw th;
            }
        }
    }

    @Override // p000X.AbstractC51152Ol3, p000X.AbstractC50896Oga
    public void A0f() {
        this.A0T = -1;
        this.A0S = -1;
        this.A0P = -1.0f;
        this.A0Q = -1.0f;
        this.A0b = -9223372036854775807L;
        this.A0a = -9223372036854775807L;
        this.A0U = 0;
        this.A07 = -1;
        this.A05 = -1;
        this.A00 = -1.0f;
        this.A06 = -1;
        A03();
        C51160OlC c51160OlC = this.A0q;
        if (c51160OlC.A09 != null) {
            C51161OlD c51161OlD = c51160OlC.A0A;
            if (c51161OlD != null) {
                c51161OlD.A00.unregisterDisplayListener(c51161OlD);
            }
            c51160OlC.A0B.A02.sendEmptyMessage(2);
        }
        this.A0G = null;
        this.A0f = false;
        this.A03 = 0;
        this.A04 = 0;
        try {
            super.A0f();
            synchronized (((AbstractC51152Ol3) this).A05) {
            }
            this.A0i.A03(((AbstractC51152Ol3) this).A05);
        } catch (Throwable th) {
            synchronized (((AbstractC51152Ol3) this).A05) {
                this.A0i.A03(((AbstractC51152Ol3) this).A05);
                throw th;
            }
        }
    }

    @Override // p000X.AbstractC51152Ol3, p000X.AbstractC50896Oga
    public void A0g(long j, boolean z) throws Exception {
        super.A0g(j, z);
        A03();
        if (this.A0k) {
            C6KO c6ko = this.A0p;
            c6ko.A02 = 0L;
            c6ko.A03 = -1L;
            c6ko.A04 = -1L;
        }
        this.A0Z = -9223372036854775807L;
        this.A09 = -9223372036854775807L;
        this.A0a = -9223372036854775807L;
        this.A03 = 0;
        this.A04 = 0;
        int i = this.A0U;
        if (i != 0) {
            this.A0b = this.A0s[i - 1];
            this.A0U = 0;
        }
        if (z) {
            long j2 = this.A0g;
            this.A0A = j2 > 0 ? SystemClock.elapsedRealtime() + j2 : -9223372036854775807L;
        } else {
            this.A0A = -9223372036854775807L;
        }
        A04();
    }

    @Override // p000X.AbstractC51152Ol3, p000X.AbstractC50896Oga
    public void A0h(boolean z, boolean z2) {
        super.A0h(z, z2);
        this.A0f = A0a().A00;
        C6KT c6kt = this.A0i;
        C6P2 c6p2 = ((AbstractC51152Ol3) this).A05;
        Handler handler = c6kt.A00;
        if (handler != null) {
            handler.post(new C6P3(c6p2, c6kt));
        }
        C51160OlC c51160OlC = this.A0q;
        c51160OlC.A08 = false;
        if (c51160OlC.A09 != null) {
            c51160OlC.A0B.A02.sendEmptyMessage(1);
            C51161OlD c51161OlD = c51160OlC.A0A;
            if (c51161OlD != null) {
                c51161OlD.A00.registerDisplayListener(c51161OlD, null);
            }
            C51160OlC.A00(c51160OlC);
        }
    }

    @Override // p000X.AbstractC51152Ol3, p000X.AbstractC50896Oga
    public void A0i(C132756Mc[] c132756McArr, long j, long j2) {
        if (this.A0b == -9223372036854775807L) {
            this.A0b = j2;
            return;
        }
        int i = this.A0U;
        long[] jArr = this.A0s;
        if (i == jArr.length) {
            AbstractC116545dq.A04("MediaCodecVideoRenderer", AbstractC10760Rg.A0W("Too many stream changes, so dropping offset: ", jArr[i - 1]));
        } else {
            this.A0U = i + 1;
        }
        int i2 = this.A0U - 1;
        jArr[i2] = j2;
        this.A0t[i2] = this.A0a;
    }

    @Override // p000X.AbstractC51152Ol3
    public int A0j(C132756Mc c132756Mc, C132756Mc c132756Mc2, C116975eZ c116975eZ) {
        C6K7 c6k7 = super.A0Y;
        int i = c132756Mc.A0Q;
        int i2 = c132756Mc.A0D;
        int i3 = c132756Mc2.A0Q;
        int i4 = c132756Mc2.A0D;
        if (!AbstractC51090Ojr.A02(c6k7, i, i2, i3, i4)) {
            C132756Mc c132756Mc3 = ((AbstractC51152Ol3) this).A04;
            if (!((c132756Mc3 == null || !super.A0G) ? false : A11(c132756Mc3)) || !c132756Mc.A0b.equals(c132756Mc2.A0b) || c132756Mc.A0K != c132756Mc2.A0K) {
                if (A0A(c132756Mc, c132756Mc2, c116975eZ.A04)) {
                    C7BC c7bc = this.A0c;
                    if (i3 <= c7bc.A02 && i4 <= c7bc.A00 && A00(c132756Mc2) <= this.A0c.A01) {
                        if (!c132756Mc.A01(c132756Mc2)) {
                            return 3;
                        }
                    }
                }
            }
            return 1;
        }
        return 0;
    }

    @Override // p000X.AbstractC51152Ol3
    public int A0k(C132756Mc c132756Mc, C6KA c6ka) {
        if (c132756Mc != null && super.A0G && A11(c132756Mc)) {
            return 20;
        }
        return A01(c132756Mc, c6ka, ((AbstractC51152Ol3) this).A0F);
    }

    @Override // p000X.AbstractC51152Ol3
    public List A0l(C132756Mc c132756Mc, C6KA c6ka, boolean z) {
        String str = c132756Mc.A0b;
        return str == null ? Collections.emptyList() : Collections.unmodifiableList(c6ka.Ais(str, z, false));
    }

    @Override // p000X.AbstractC51152Ol3
    public void A0n() throws Exception {
        super.A0n();
        this.A01 = 0;
    }

    @Override // p000X.AbstractC51152Ol3
    public void A0o() {
        try {
            super.A0o();
        } finally {
            this.A01 = 0;
            Surface surface = this.A0E;
            if (surface != null) {
                if (this.A0F == surface) {
                    this.A0F = null;
                }
                surface.release();
                this.A0E = null;
            }
        }
    }

    @Override // p000X.AbstractC51152Ol3
    public void A0q(long j) {
        this.A01--;
        while (true) {
            int i = this.A0U;
            if (i == 0) {
                return;
            }
            long[] jArr = this.A0t;
            if (j < jArr[0]) {
                return;
            }
            long[] jArr2 = this.A0s;
            this.A0b = jArr2[0];
            int i2 = i - 1;
            this.A0U = i2;
            System.arraycopy(jArr2, 1, jArr2, 0, i2);
            System.arraycopy(jArr, 1, jArr, 0, this.A0U);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x015d  */
    @Override // p000X.AbstractC51152Ol3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0r(MediaCrypto mediaCrypto, C132756Mc c132756Mc, InterfaceC165207nX interfaceC165207nX, C116975eZ c116975eZ) throws Throwable {
        boolean z;
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        C132756Mc[] c132756McArr = ((AbstractC50896Oga) this).A09;
        if (c132756McArr == null) {
            AbstractC116205dI.A01(c132756McArr);
            throw C0RU.createAndThrow();
        }
        int iMax = c132756Mc.A0Q;
        int iMax2 = c132756Mc.A0D;
        int iA00 = A00(c132756Mc);
        if (c132756McArr.length != 1) {
            boolean z2 = false;
            for (C132756Mc c132756Mc2 : c132756McArr) {
                if (A0A(c132756Mc, c132756Mc2, c116975eZ.A04)) {
                    int i = c132756Mc2.A0Q;
                    if (i != -1) {
                        boolean z3 = c132756Mc2.A0D == -1;
                        z2 |= z3;
                        iMax = Math.max(iMax, i);
                        iMax2 = Math.max(iMax2, c132756Mc2.A0D);
                        iA00 = Math.max(iA00, A00(c132756Mc2));
                    }
                }
            }
            if (z2) {
                AbstractC116545dq.A04("MediaCodecVideoRenderer", AbstractC10760Rg.A0C(iMax, iMax2, "Resolutions unknown. Codec max resolution: ", "x"));
                int i2 = iMax;
                int i3 = 0;
                boolean z4 = false;
                int i4 = iMax2;
                if (iMax2 > iMax) {
                    z4 = true;
                    i2 = iMax2;
                    i4 = iMax;
                }
                float f = i4 / i2;
                int[] iArr = A0w;
                while (true) {
                    int i5 = iArr[i3];
                    int i6 = (int) (i5 * f);
                    if (i5 <= i2 || i6 <= i4) {
                        break;
                    }
                    int i7 = i6;
                    if (!z4) {
                        i7 = i5;
                        i5 = i6;
                    }
                    Point pointA04 = c116975eZ.A04(i7, i5);
                    if (c116975eZ.A09(pointA04.x, pointA04.y, c132756Mc.A01)) {
                        iMax = Math.max(iMax, pointA04.x);
                        iMax2 = Math.max(iMax2, pointA04.y);
                        iA00 = Math.max(iA00, A02(c132756Mc.A0b, iMax, iMax2));
                        AbstractC116545dq.A04("MediaCodecVideoRenderer", AbstractC10760Rg.A0C(iMax, iMax2, "Codec max resolution adjusted to: ", "x"));
                        break;
                    }
                    i3++;
                    if (i3 >= 9) {
                        break;
                    }
                }
            }
        }
        C7BC c7bc = new C7BC(iMax, iMax2, iA00);
        this.A0c = c7bc;
        MediaFormat mediaFormat = new MediaFormat();
        String str = c132756Mc.A0b;
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger(Property.ICON_TEXT_FIT_WIDTH, iMax);
        mediaFormat.setInteger(Property.ICON_TEXT_FIT_HEIGHT, iMax2);
        if (!this.A0j || !"video/x-vnd.on2.vp9".equals(str)) {
            C6PG.A02(mediaFormat, c132756Mc.A0c);
        }
        float f2 = c132756Mc.A01;
        if (f2 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f2);
        }
        C6PG.A01(mediaFormat, "rotation-degrees", c132756Mc.A0K);
        C6PG.A00(mediaFormat, c132756Mc.A0S);
        mediaFormat.setInteger("max-width", c7bc.A02);
        mediaFormat.setInteger("max-height", c7bc.A00);
        C6PG.A01(mediaFormat, "max-input-size", c7bc.A01);
        int i8 = Util.A00;
        mediaFormat.setInteger("priority", 0);
        C6K7 c6k7 = super.A0Y;
        AbstractC51090Ojr.A01(mediaFormat, c6k7);
        if (this.A0F == null) {
            AbstractC116205dI.A06(A0B(c116975eZ));
            Surface surfaceA00 = this.A0E;
            if (surfaceA00 == null) {
                surfaceA00 = DummySurface.A00(c116975eZ.A06);
                this.A0E = surfaceA00;
            }
            this.A0F = surfaceA00;
        }
        boolean z5 = false;
        if (!c6k7.A0H || (codecCapabilities = c116975eZ.A00) == null) {
            z = false;
        } else {
            z = true;
            if (!codecCapabilities.isFeatureSupported("low-latency")) {
            }
        }
        if (c116975eZ.A03.equals("c2.android.av1-dav1d.decoder") && c6k7.A0B) {
            z5 = true;
        }
        if (i8 >= 30 && z && !z5) {
            mediaFormat.setFeatureEnabled("low-latency", true);
            mediaFormat.setInteger("low-latency", 1);
        }
        interfaceC165207nX.AHZ(mediaCrypto, mediaFormat, this.A0F, this.A0I);
        if (this.A0f) {
            this.A0G = new C54275QzV(interfaceC165207nX, this);
        }
    }

    @Override // p000X.AbstractC51152Ol3
    public void A0s(MediaFormat mediaFormat, InterfaceC56015RuL interfaceC56015RuL) {
        boolean z;
        int integer;
        this.A0D = mediaFormat;
        if (mediaFormat.containsKey(MediaCodecVideoDecoder.FORMAT_KEY_CROP_RIGHT) && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey(MediaCodecVideoDecoder.FORMAT_KEY_CROP_BOTTOM) && mediaFormat.containsKey("crop-top")) {
            z = true;
            integer = (mediaFormat.getInteger(MediaCodecVideoDecoder.FORMAT_KEY_CROP_RIGHT) - mediaFormat.getInteger("crop-left")) + 1;
        } else {
            z = false;
            integer = mediaFormat.getInteger(Property.ICON_TEXT_FIT_WIDTH);
        }
        this.A0T = integer;
        int integer2 = z ? (mediaFormat.getInteger(MediaCodecVideoDecoder.FORMAT_KEY_CROP_BOTTOM) - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger(Property.ICON_TEXT_FIT_HEIGHT);
        this.A0S = integer2;
        float f = this.A0Q;
        this.A0P = f;
        int i = this.A0V;
        if (i == 90 || i == 270) {
            int i2 = this.A0T;
            this.A0T = integer2;
            this.A0S = i2;
            this.A0P = 1.0f / f;
        }
        interfaceC56015RuL.D6W(this.A0W);
        this.A0p.A06(((AbstractC51152Ol3) this).A04.A01);
    }

    @Override // p000X.AbstractC51152Ol3
    public void A0t(C132756Mc c132756Mc) {
        int iA00;
        if (!(c132756Mc != null && super.A0G && A11(c132756Mc)) && ((iA00 = AbstractC116625dy.A00(EnumC116635dz.A07)) <= 0 || c132756Mc == null || c132756Mc.A0Q <= iA00)) {
            return;
        }
        this.A0o.A02 = false;
    }

    @Override // p000X.AbstractC51152Ol3
    public void A0u(C132756Mc c132756Mc) throws Exception {
        super.A0u(c132756Mc);
        this.A0i.A01(c132756Mc, null);
        this.A0Q = c132756Mc.A02;
        this.A0V = c132756Mc.A0K;
    }

    @Override // p000X.AbstractC51152Ol3
    public void A0v(C132756Mc c132756Mc) throws IllegalAccessException, InstantiationException, ClassNotFoundException, Ot0, IllegalArgumentException, InvocationTargetException {
        this.A0o.A00(c132756Mc);
    }

    @Override // p000X.AbstractC51152Ol3
    public void A0w(C132756Mc c132756Mc) throws IllegalAccessException, InstantiationException, ClassNotFoundException, Ot0, IllegalArgumentException, InvocationTargetException {
        this.A0o.A00(c132756Mc);
    }

    @Override // p000X.AbstractC51152Ol3
    public void A0x(C6KI c6ki) {
        this.A01++;
        this.A0a = Math.max(c6ki.A00, this.A0a);
    }

    @Override // p000X.AbstractC51152Ol3
    public void A0y(String str, long j) {
        C6KT c6kt = this.A0i;
        Handler handler = c6kt.A00;
        if (handler != null) {
            handler.post(new RunnableC51104OkA(c6kt, str, j));
        }
        this.A0K = A0C(str);
        if (this.A0k) {
            Util.A0N(this.A0o.A05.A0h);
        }
    }

    @Override // p000X.AbstractC51152Ol3
    public boolean A0z() {
        return true;
    }

    @Override // p000X.AbstractC51152Ol3
    public boolean A10() {
        return this.A0d && SystemClock.elapsedRealtime() - this.A0C < 500;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0066, code lost:
    
        if (r27 < (-30000)) goto L26;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e4  */
    @Override // p000X.AbstractC51152Ol3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A12(InterfaceC56015RuL interfaceC56015RuL, ByteBuffer byteBuffer, int i, int i2, long j, long j2, long j3, boolean z) throws Exception {
        long j4;
        long j5;
        long j6;
        ChoreographerFrameCallbackC51156Ol8 choreographerFrameCallbackC51156Ol8;
        long j7;
        C6P2 c6p2;
        int i3;
        float f;
        int iA0X;
        long j8;
        long j9;
        InterfaceC165207nX interfaceC165207nX = ((AbstractC51152Ol3) this).A07;
        if (interfaceC165207nX != null && !this.A0L && interfaceC165207nX.BKS() > 30) {
            if (((AbstractC51152Ol3) this).A04 != null) {
                Pair pairB58 = interfaceC165207nX.B58();
                if (AnonymousClass001.A07(pairB58.first) > 0) {
                    ((AbstractC51152Ol3) this).A05.A00(pairB58);
                }
            }
            this.A0L = true;
        }
        if (this.A09 == -9223372036854775807L) {
            this.A09 = j;
        }
        if (j3 != this.A0Z) {
            this.A0p.A07(j3);
            this.A0Z = j3;
        }
        long j10 = j3 - this.A0b;
        if (!z) {
            long j11 = j3 - j;
            if (this.A0F != this.A0E) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
                boolean z2 = ((AbstractC50896Oga) this).A01 == 2;
                try {
                    try {
                        if (this.A0O) {
                            if (z2) {
                                long j12 = jElapsedRealtime - this.A0B;
                                if (j11 >= -30000 || j12 <= 100000) {
                                    if (j != this.A09) {
                                        long jNanoTime = System.nanoTime();
                                        long j13 = jNanoTime + ((j11 - (jElapsedRealtime - j2)) * 1000);
                                        C51160OlC c51160OlC = this.A0q;
                                        long j14 = 1000 * j3;
                                        boolean z3 = c51160OlC.A08;
                                        boolean z4 = z3;
                                        if (z3) {
                                            if (j3 != c51160OlC.A02) {
                                                c51160OlC.A01++;
                                                c51160OlC.A00 = c51160OlC.A03;
                                            }
                                            long j15 = c51160OlC.A01;
                                            long j16 = c51160OlC.A04;
                                            long j17 = j14 - j16;
                                            if (j15 >= 6) {
                                                j6 = c51160OlC.A00 + (j17 / j15);
                                                long j18 = c51160OlC.A05;
                                                if (Math.abs((j13 - j18) - (j6 - j16)) <= 20000000) {
                                                    j5 = (j18 + j6) - j16;
                                                    if (!z4) {
                                                    }
                                                    c51160OlC.A02 = j3;
                                                    c51160OlC.A03 = j6;
                                                    choreographerFrameCallbackC51156Ol8 = c51160OlC.A0B;
                                                    if (choreographerFrameCallbackC51156Ol8 != null) {
                                                        j8 = choreographerFrameCallbackC51156Ol8.A04;
                                                        if (j8 != -9223372036854775807L) {
                                                        }
                                                    }
                                                    j7 = (j5 - jNanoTime) / 1000;
                                                    if (j7 >= -500000) {
                                                        if (j7 >= -30000) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                if (Math.abs((j13 - c51160OlC.A05) - j17) > 20000000) {
                                                }
                                                j5 = j13;
                                                j6 = j14;
                                                if (!z4) {
                                                }
                                                c51160OlC.A02 = j3;
                                                c51160OlC.A03 = j6;
                                                choreographerFrameCallbackC51156Ol8 = c51160OlC.A0B;
                                                if (choreographerFrameCallbackC51156Ol8 != null) {
                                                }
                                                j7 = (j5 - jNanoTime) / 1000;
                                                if (j7 >= -500000) {
                                                }
                                            }
                                            c51160OlC.A08 = false;
                                            z4 = false;
                                            j5 = j13;
                                            j6 = j14;
                                            if (!z4) {
                                            }
                                            c51160OlC.A02 = j3;
                                            c51160OlC.A03 = j6;
                                            choreographerFrameCallbackC51156Ol8 = c51160OlC.A0B;
                                            if (choreographerFrameCallbackC51156Ol8 != null) {
                                            }
                                            j7 = (j5 - jNanoTime) / 1000;
                                            if (j7 >= -500000) {
                                            }
                                        } else {
                                            j5 = j13;
                                            j6 = j14;
                                            if (!z4) {
                                                c51160OlC.A04 = j14;
                                                c51160OlC.A05 = j13;
                                                c51160OlC.A01 = 0L;
                                                c51160OlC.A08 = true;
                                            }
                                            c51160OlC.A02 = j3;
                                            c51160OlC.A03 = j6;
                                            choreographerFrameCallbackC51156Ol8 = c51160OlC.A0B;
                                            if (choreographerFrameCallbackC51156Ol8 != null && c51160OlC.A06 != -9223372036854775807L) {
                                                j8 = choreographerFrameCallbackC51156Ol8.A04;
                                                if (j8 != -9223372036854775807L) {
                                                    long j19 = c51160OlC.A06;
                                                    long j20 = j8 + (((j5 - j8) / j19) * j19);
                                                    if (j5 <= j20) {
                                                        j9 = j20 - j19;
                                                    } else {
                                                        j9 = j20;
                                                        j20 = j19 + j20;
                                                    }
                                                    if (j20 - j5 >= j5 - j9) {
                                                        j20 = j9;
                                                    }
                                                    j5 = j20 - c51160OlC.A07;
                                                }
                                            }
                                            j7 = (j5 - jNanoTime) / 1000;
                                            if (j7 >= -500000 && (iA0X = A0X(j)) != 0) {
                                                ((AbstractC51152Ol3) this).A05.A06++;
                                                A07(this.A01 + iA0X);
                                                A0n();
                                            } else {
                                                if (j7 >= -30000) {
                                                    AbstractC115865ce.A01("dropVideoBuffer");
                                                    interfaceC56015RuL.Cmy(i);
                                                    AbstractC115865ce.A00();
                                                    A07(1);
                                                    return true;
                                                }
                                                if (j7 < 50000) {
                                                    if (this.A0k) {
                                                        A08(interfaceC56015RuL, i, j10, j5);
                                                    } else {
                                                        A05();
                                                        C132756Mc c132756Mc = ((AbstractC51152Ol3) this).A04;
                                                        MediaFormat mediaFormat = this.A0D;
                                                        InterfaceC161827hk interfaceC161827hk = this.A0H;
                                                        if (interfaceC161827hk != null) {
                                                            interfaceC161827hk.Cda(mediaFormat, c132756Mc, j10, j5);
                                                        }
                                                        AbstractC115865ce.A01("releaseOutputBuffer");
                                                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                                        interfaceC56015RuL.Cmu(i, j5);
                                                        ((AbstractC51152Ol3) this).A02 += SystemClock.elapsedRealtime() - jElapsedRealtime2;
                                                        this.A0B = SystemClock.elapsedRealtime() * 1000;
                                                        ((AbstractC51152Ol3) this).A05.A09++;
                                                        A04();
                                                        A14();
                                                        A06();
                                                        AbstractC115865ce.A00();
                                                    }
                                                    j4 = -9223372036854775807L;
                                                } else {
                                                    float f2 = ((AbstractC51152Ol3) this).A04.A01;
                                                    float f3 = f2 != -1.0f ? f2 : 30.0f;
                                                    UUID uuid = AbstractC51151Ol2.A04;
                                                    int iA0C = (int) Util.A0C(j);
                                                    int iA0C2 = (int) Util.A0C(j11);
                                                    if (iA0C2 > 1000 && iA0C2 < 10000) {
                                                        int i4 = iA0C + iA0C2;
                                                        int i5 = this.A03;
                                                        int i6 = i5 + this.A04;
                                                        if (i4 > i6 + SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) {
                                                            if (iA0C <= i5 || iA0C >= i6) {
                                                                if (iA0C > i6) {
                                                                    c6p2 = ((AbstractC51152Ol3) this).A05;
                                                                    i3 = c6p2.A0E;
                                                                    f = iA0C2;
                                                                }
                                                                this.A03 = iA0C;
                                                                this.A04 = iA0C2;
                                                                return false;
                                                            }
                                                            c6p2 = ((AbstractC51152Ol3) this).A05;
                                                            i3 = c6p2.A0E;
                                                            f = i4 - i6;
                                                            c6p2.A0E = i3 + ((int) ((f * f3) / 1000.0d));
                                                            this.A03 = iA0C;
                                                            this.A04 = iA0C2;
                                                            return false;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        j4 = -9223372036854775807L;
                        long jNanoTime2 = System.nanoTime();
                        if (this.A0k) {
                            A08(interfaceC56015RuL, i, j10, jNanoTime2);
                        } else {
                            A05();
                            C132756Mc c132756Mc2 = ((AbstractC51152Ol3) this).A04;
                            MediaFormat mediaFormat2 = this.A0D;
                            InterfaceC161827hk interfaceC161827hk2 = this.A0H;
                            if (interfaceC161827hk2 != null) {
                                interfaceC161827hk2.Cda(mediaFormat2, c132756Mc2, j10, jNanoTime2);
                            }
                            AbstractC115865ce.A01("releaseOutputBuffer");
                            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                            interfaceC56015RuL.Cmu(i, jNanoTime2);
                            ((AbstractC51152Ol3) this).A02 += SystemClock.elapsedRealtime() - jElapsedRealtime3;
                            this.A0B = SystemClock.elapsedRealtime() * 1000;
                            ((AbstractC51152Ol3) this).A05.A09++;
                            A04();
                            A14();
                            A06();
                            AbstractC115865ce.A00();
                        }
                    } catch (Throwable th) {
                        AbstractC115865ce.A00();
                        throw th;
                    }
                } catch (IllegalStateException e) {
                    if (!A09()) {
                        throw e;
                    }
                }
            }
            return false;
        }
        AbstractC115865ce.A01("skipVideoBuffer");
        interfaceC56015RuL.Cmy(i);
        AbstractC115865ce.A00();
        ((AbstractC51152Ol3) this).A05.A0B++;
        j4 = -9223372036854775807L;
        this.A0Y = j4;
        return true;
    }

    @Override // p000X.AbstractC51152Ol3
    public boolean A13(C116975eZ c116975eZ) {
        Surface surface = this.A0F;
        if ((surface == null || !(this.A0J || surface.isValid())) && !A0B(c116975eZ)) {
            return false;
        }
        C6KW c6kw = this.A0r;
        String str = c116975eZ.A03;
        C6K2 c6k2 = c6kw.A01;
        Handler handler = c6kw.A00;
        if (handler == null || c6k2 == null) {
            return true;
        }
        handler.post(new RunnableC51158OlA(c6k2, str));
        return true;
    }

    public void A14() {
        if (this.A0O) {
            return;
        }
        this.A0O = true;
        this.A0i.A04(this.A0F);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010c  */
    @Override // p000X.AbstractC50896Oga, p000X.InterfaceC55597RlK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BQT(int i, Object obj) throws Exception {
        Surface surface;
        boolean z;
        if (i != 1) {
            if (i == 4) {
                int iIntValue = ((Number) obj).intValue();
                this.A0W = iIntValue;
                InterfaceC165207nX interfaceC165207nX = ((AbstractC51152Ol3) this).A07;
                if (interfaceC165207nX != null) {
                    interfaceC165207nX.D6W(iIntValue);
                    return;
                }
                return;
            }
            if (i == 7) {
                this.A0H = (InterfaceC161827hk) obj;
                return;
            }
            if (i != 10001) {
                if (i == 13) {
                    AbstractC116205dI.A01(obj);
                    Collection collection = (Collection) obj;
                    C51159OlB c51159OlB = this.A0o;
                    CopyOnWriteArrayList copyOnWriteArrayList = c51159OlB.A01;
                    if (copyOnWriteArrayList == null) {
                        c51159OlB.A01 = new CopyOnWriteArrayList(collection);
                        return;
                    } else {
                        copyOnWriteArrayList.clear();
                        c51159OlB.A01.addAll(collection);
                        return;
                    }
                }
                if (i == 14) {
                    AbstractC116205dI.A01(obj);
                    C6MU c6mu = (C6MU) obj;
                    if (c6mu.A01 == 0 || c6mu.A00 == 0 || (surface = this.A0F) == null) {
                        return;
                    }
                    C51159OlB c51159OlB2 = this.A0o;
                    Pair pair = c51159OlB2.A00;
                    if (pair != null && pair.first.equals(surface) && c51159OlB2.A00.second.equals(c6mu)) {
                        return;
                    }
                    c51159OlB2.A00 = Pair.create(surface, c6mu);
                    return;
                }
                return;
            }
            return;
        }
        Surface surfaceA00 = (Surface) obj;
        if (surfaceA00 == null) {
            Surface surface2 = this.A0E;
            if (surface2 != null) {
                surfaceA00 = surface2;
            } else {
                C116975eZ c116975eZ = ((AbstractC51152Ol3) this).A08;
                if (c116975eZ != null && A0B(c116975eZ)) {
                    surfaceA00 = DummySurface.A00(c116975eZ.A06);
                    this.A0E = surfaceA00;
                }
            }
        }
        boolean zA02 = AbstractC116625dy.A02(EnumC116615dx.A0W);
        if (this.A0F == surfaceA00) {
            if (surfaceA00 == null || surfaceA00 == this.A0E) {
                return;
            }
            int i2 = this.A07;
            if (i2 != -1 || this.A05 != -1) {
                this.A0i.A02(new C6KV(i2, this.A05, this.A00));
            }
            if (this.A0O) {
                this.A0i.A04(this.A0F);
                return;
            }
            return;
        }
        this.A0F = surfaceA00;
        this.A0C = SystemClock.elapsedRealtime();
        int i3 = ((AbstractC50896Oga) this).A01;
        if (this.A0N) {
            z = BaO();
        }
        if (i3 == 1 || i3 == 2) {
            InterfaceC165207nX interfaceC165207nX2 = ((AbstractC51152Ol3) this).A07;
            if (interfaceC165207nX2 == null || surfaceA00 == null || this.A0K) {
                A0o();
                A0p();
                if (surfaceA00 != null) {
                    if (surfaceA00 != this.A0E) {
                        int i4 = this.A07;
                        if (i4 != -1 || this.A05 != -1) {
                            this.A0i.A02(new C6KV(i4, this.A05, this.A00));
                        }
                        A03();
                        if (i3 == 2 || z) {
                            long j = this.A0g;
                            this.A0A = j > 0 ? SystemClock.elapsedRealtime() + j : -9223372036854775807L;
                            return;
                        }
                        return;
                    }
                }
            } else {
                if (zA02) {
                    try {
                        interfaceC165207nX2.D2P(surfaceA00);
                    } catch (IllegalStateException unused) {
                        A0o();
                        A0p();
                    }
                } else {
                    interfaceC165207nX2.D2P(surfaceA00);
                }
                if (surfaceA00 != this.A0E) {
                }
            }
        } else if (surfaceA00 != null) {
        }
        this.A07 = -1;
        this.A05 = -1;
        this.A00 = -1.0f;
        this.A06 = -1;
        A03();
    }

    @Override // p000X.InterfaceC56110RwA
    public boolean BX2() {
        return ((AbstractC51152Ol3) this).A0E;
    }

    @Override // p000X.AbstractC51152Ol3, p000X.InterfaceC56110RwA
    public boolean BaO() {
        Surface surface;
        Surface surface2;
        if (super.BaO() && !this.A0O && (((surface2 = this.A0E) == null || this.A0F != surface2) && ((AbstractC51152Ol3) this).A07 != null && !this.A0f)) {
            ((AbstractC50896Oga) this).A07 = C0RG.A0Y;
        }
        if (!super.BaO() || ((this.A0e && this.A0F == null) || !(this.A0O || (((surface = this.A0E) != null && this.A0F == surface) || ((AbstractC51152Ol3) this).A07 == null || this.A0f)))) {
            long j = this.A0A;
            if (j != -9223372036854775807L) {
                if (SystemClock.elapsedRealtime() >= j) {
                    this.A0A = -9223372036854775807L;
                }
            }
            return false;
        }
        this.A0A = -9223372036854775807L;
        return true;
    }

    @Override // p000X.AbstractC51152Ol3, p000X.InterfaceC56110RwA
    public void Cpp(long j, long j2) throws Exception {
        super.Cpp(j, j2);
    }

    @Override // p000X.InterfaceC56110RwA, p000X.InterfaceC55898Rs0
    public String getName() {
        return "MediaCodecVideoRenderer";
    }
}
