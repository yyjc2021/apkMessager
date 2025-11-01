package p000X;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Display;
import android.view.Surface;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.video.PlaceholderSurface;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.webrtc.legacy.MediaCodecVideoDecoder;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.OtU, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51447OtU extends AbstractC51441OtO {
    public static boolean A0d;
    public static boolean A0e;
    public static final int[] A0f = {1920, 1600, 1440, 1280, AppLinksTransportProvider.DATAX_OUTGOING_MTU, 854, HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT, 540, 480};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public Surface A0B;
    public C6KV A0C;
    public C6KV A0D;
    public C54140Qq3 A0E;
    public PlaceholderSurface A0F;
    public InterfaceC161827hk A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public int A0R;
    public long A0S;
    public long A0T;
    public C52517Pok A0U;
    public boolean A0V;
    public final int A0W;
    public final long A0X;
    public final Context A0Y;
    public final C52693Prl A0Z;
    public final C6KO A0a;
    public final C6KT A0b;
    public final boolean A0c;

    /* JADX WARN: Removed duplicated region for block: B:6:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC51447OtU(Context context, Handler handler, InterfaceC55601RlO interfaceC55601RlO, C6KA c6ka, InterfaceC161257gp interfaceC161257gp, int i, long j, boolean z, boolean z2) {
        boolean z3;
        super(interfaceC55601RlO, c6ka, 30.0f, 2, true);
        this.A0M = true;
        this.A0H = true;
        this.A0L = false;
        this.A0X = j;
        this.A0W = i;
        Context applicationContext = context.getApplicationContext();
        this.A0Y = applicationContext;
        C6KO c6ko = new C6KO(applicationContext);
        this.A0a = c6ko;
        this.A0b = new C6KT(handler, interfaceC161257gp);
        C52693Prl c52693Prl = new C52693Prl();
        c52693Prl.A04 = c6ko;
        c52693Prl.A03 = this;
        c52693Prl.A06 = AbstractC50863Ofy.A11();
        c52693Prl.A05 = AbstractC50863Ofy.A11();
        c52693Prl.A08 = true;
        C6KV c6kv = C6KV.A03;
        c52693Prl.A02 = c6kv;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0Z = c52693Prl;
        this.A0c = "NVIDIA".equals(Util.A03);
        if (Util.A00 == 29) {
            z3 = Util.A04.startsWith("Pixel ");
        }
        this.A0I = z3;
        this.A07 = -9223372036854775807L;
        this.A02 = 1;
        this.A0C = c6kv;
        this.A03 = 0;
        this.A0D = null;
        this.A0M = z;
        this.A0H = false;
        this.A0L = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0058 A[EDGE_INSN: B:28:0x0055->B:29:0x0058 BREAK  A[LOOP:0: B:24:0x0043->B:54:0x00a9], PHI: r1 r3 r10
      0x0058: PHI (r1v6 boolean) = (r1v1 boolean), (r1v9 boolean) binds: [B:56:0x00ae, B:28:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x0058: PHI (r3v6 X.5eZ) = (r3v1 X.5eZ), (r3v7 X.5eZ) binds: [B:56:0x00ae, B:28:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x0058: PHI (r10v2 boolean) = (r10v0 boolean), (r10v3 boolean) binds: [B:56:0x00ae, B:28:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(Context context, C132756Mc c132756Mc, C6KA c6ka) {
        boolean z;
        int i;
        String str = c132756Mc.A0b;
        int i2 = 0;
        if (!AbstractC116985ea.A09(str)) {
            return 128;
        }
        boolean zA1S = AnonymousClass001.A1S(c132756Mc.A0T);
        List listA03 = A03(context, c132756Mc, c6ka, zA1S, false);
        if (zA1S && listA03.isEmpty()) {
            listA03 = A03(context, c132756Mc, c6ka, false, false);
        }
        if (listA03.isEmpty()) {
            return 129;
        }
        int i3 = c132756Mc.A07;
        if (i3 != 0 && i3 != 2) {
            return 130;
        }
        C116975eZ c116975eZ = (C116975eZ) listA03.get(0);
        boolean zA0A = c116975eZ.A0A(c132756Mc);
        if (zA0A) {
            z = true;
            if (zA0A) {
            }
        } else {
            for (int i4 = 1; i4 < listA03.size(); i4++) {
                C116975eZ c116975eZ2 = (C116975eZ) listA03.get(i4);
                if (c116975eZ2.A0A(c132756Mc)) {
                    c116975eZ = c116975eZ2;
                    z = false;
                    zA0A = true;
                    break;
                }
            }
            z = true;
            i = zA0A ? 4 : 3;
        }
        int i5 = c116975eZ.A0B(c132756Mc) ? 16 : 8;
        int i6 = c116975eZ.A05 ? 64 : 0;
        int i7 = z ? 128 : 0;
        if ("video/dolby-vision".equals(str) && !A06(context)) {
            i7 = 256;
        }
        if (zA0A) {
            List listA032 = A03(context, c132756Mc, c6ka, zA1S, true);
            if (!listA032.isEmpty()) {
                C116975eZ c116975eZ3 = (C116975eZ) C116805eG.A03(c132756Mc, listA032).get(0);
                if (c116975eZ3.A0A(c132756Mc) && c116975eZ3.A0B(c132756Mc)) {
                    i2 = 32;
                }
            }
        }
        return i | i5 | i2 | i6 | i7;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A01(C132756Mc c132756Mc, C116975eZ c116975eZ) {
        String str;
        int i;
        int i2;
        int i3;
        int iA07;
        int i4 = c132756Mc.A0Q;
        int i5 = c132756Mc.A0D;
        if (i4 != -1 && i5 != -1) {
            String str2 = c132756Mc.A0b;
            if ("video/dolby-vision".equals(str2)) {
                Pair pairA00 = C116805eG.A00(c132756Mc);
                str2 = (pairA00 == null || !((iA07 = AbstractC50864Ofz.A07(pairA00)) == 512 || iA07 == 1 || iA07 == 2)) ? "video/hevc" : "video/avc";
            }
            switch (str2.hashCode()) {
                case -1664118616:
                    str = "video/3gpp";
                    if (str2.equals(str)) {
                        i = i4 * i5;
                        i2 = i * 3;
                        i3 = 4;
                        break;
                    }
                    break;
                case -1662735862:
                    str = "video/av01";
                    if (str2.equals(str)) {
                    }
                    break;
                case -1662541442:
                    if (str2.equals("video/hevc")) {
                        break;
                    }
                    break;
                case 1187890754:
                    str = "video/mp4v-es";
                    if (str2.equals(str)) {
                    }
                    break;
                case 1331836730:
                    if (str2.equals("video/avc")) {
                        String strA00 = AbstractC93724aA.A00(593);
                        String str3 = Util.A04;
                        if (!strA00.equals(str3)) {
                            if ("Amazon".equals(Util.A03)) {
                                if (!"KFSOWI".equals(str3)) {
                                    if ("AFTS".equals(str3) && c116975eZ.A06) {
                                    }
                                }
                            }
                            i = (((i4 + 16) - 1) / 16) * (((i5 + 16) - 1) / 16) * 16 * 16;
                            i2 = i * 3;
                            i3 = 4;
                            break;
                        }
                    }
                    break;
                case 1599127256:
                    str = "video/x-vnd.on2.vp8";
                    if (str2.equals(str)) {
                    }
                    break;
                case 1599127257:
                    if (str2.equals("video/x-vnd.on2.vp9")) {
                        i2 = i4 * i5 * 3;
                        i3 = 8;
                        break;
                    }
                    break;
            }
        }
        return -1;
    }

    public static int A02(C132756Mc c132756Mc, C116975eZ c116975eZ) {
        int i = c132756Mc.A0E;
        if (i == -1) {
            return A01(c132756Mc, c116975eZ);
        }
        List list = c132756Mc.A0c;
        int size = list.size();
        int length = 0;
        for (int i2 = 0; i2 < size; i2++) {
            length += AbstractC50863Ofy.A1X(list, i2).length;
        }
        return i + length;
    }

    public static List A03(Context context, C132756Mc c132756Mc, C6KA c6ka, boolean z, boolean z2) {
        String str = c132756Mc.A0b;
        if (str == null) {
            return ImmutableList.m410of();
        }
        if ("video/dolby-vision".equals(str) && !A06(context)) {
            String strA02 = C116805eG.A02(c132756Mc);
            List listM410of = strA02 == null ? ImmutableList.m410of() : c6ka.Ais(strA02, z, z2);
            if (!listM410of.isEmpty()) {
                return listM410of;
            }
        }
        List listAis = c6ka.Ais(str, z, z2);
        String strA022 = C116805eG.A02(c132756Mc);
        List listM410of2 = strA022 == null ? ImmutableList.m410of() : c6ka.Ais(strA022, z, z2);
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.addAll(listAis);
        return C1C4.A02(builder, listM410of2);
    }

    private void A04(InterfaceC56015RuL interfaceC56015RuL, int i) {
        AbstractC115865ce.A01(AbstractC93724aA.A00(1599));
        interfaceC56015RuL.Cmy(i);
        AbstractC115865ce.A00();
        ((AbstractC51441OtO) this).A0D.A0B++;
    }

    public static void A05(AbstractC51447OtU abstractC51447OtU) {
        InterfaceC56015RuL interfaceC56015RuL;
        abstractC51447OtU.A0P = false;
        if (!abstractC51447OtU.A0Q || (interfaceC56015RuL = ((AbstractC51441OtO) abstractC51447OtU).A0I) == null) {
            return;
        }
        abstractC51447OtU.A0E = new C54140Qq3(interfaceC56015RuL, abstractC51447OtU);
    }

    public static boolean A06(Context context) {
        Display display;
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        if (displayManager != null && (display = displayManager.getDisplay(0)) != null && display.isHdr()) {
            for (int i : display.getHdrCapabilities().getSupportedHdrTypes()) {
                if (i == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x0026. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0020 A[Catch: all -> 0x0074, TryCatch #0 {, blocks: (B:8:0x000d, B:10:0x0011, B:12:0x0017, B:13:0x001d, B:25:0x0041, B:41:0x006b, B:14:0x0020, B:15:0x0026, B:37:0x0062, B:42:0x0070), top: B:48:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A07(String str) {
        String str2;
        String str3;
        boolean z;
        String str4;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (C6NR.class) {
            if (!A0e) {
                if (Util.A00 <= 28) {
                    String str5 = Util.A01;
                    switch (str5.hashCode()) {
                        case -1339091551:
                            str4 = "dangal";
                            if (!str5.equals(str4)) {
                                str2 = Util.A04;
                                switch (str2.hashCode()) {
                                    case -349662828:
                                        str3 = "AFTJMST12";
                                        if (!str2.equals(str3)) {
                                            z = false;
                                            break;
                                        }
                                        break;
                                    case -321033677:
                                        str3 = "AFTKMST12";
                                        if (!str2.equals(str3)) {
                                        }
                                        break;
                                    case 2006354:
                                        str3 = "AFTA";
                                        if (!str2.equals(str3)) {
                                        }
                                        break;
                                    case 2006367:
                                        str3 = "AFTN";
                                        if (!str2.equals(str3)) {
                                        }
                                        break;
                                    case 2006371:
                                        str3 = "AFTR";
                                        if (!str2.equals(str3)) {
                                        }
                                        break;
                                    case 1785421873:
                                        str3 = "AFTEU011";
                                        if (!str2.equals(str3)) {
                                        }
                                        break;
                                    case 1785421876:
                                        str3 = "AFTEU014";
                                        if (!str2.equals(str3)) {
                                        }
                                        break;
                                    case 1798172390:
                                        str3 = "AFTSO001";
                                        if (!str2.equals(str3)) {
                                        }
                                        break;
                                    case 2119412532:
                                        str3 = "AFTEUFF014";
                                        if (!str2.equals(str3)) {
                                        }
                                        break;
                                    default:
                                        z = false;
                                        break;
                                }
                            }
                            z = true;
                            break;
                        case -1220081023:
                            str4 = "dangalFHD";
                            if (!str5.equals(str4)) {
                            }
                            z = true;
                            break;
                        case -1220066608:
                            str4 = "dangalUHD";
                            if (!str5.equals(str4)) {
                            }
                            z = true;
                            break;
                        case -1012436106:
                            str4 = "oneday";
                            if (!str5.equals(str4)) {
                            }
                            z = true;
                            break;
                        case -760312546:
                            str4 = "aquaman";
                            if (!str5.equals(str4)) {
                            }
                            z = true;
                            break;
                        case -64886864:
                            str4 = "magnolia";
                            if (!str5.equals(str4)) {
                            }
                            z = true;
                            break;
                        case 3415681:
                            str4 = "once";
                            if (!str5.equals(str4)) {
                            }
                            z = true;
                            break;
                        case 825323514:
                            str4 = "machuca";
                            if (!str5.equals(str4)) {
                            }
                            z = true;
                            break;
                        default:
                            str2 = Util.A04;
                            switch (str2.hashCode()) {
                                case -349662828:
                                    break;
                                case -321033677:
                                    break;
                                case 2006354:
                                    break;
                                case 2006367:
                                    break;
                                case 2006371:
                                    break;
                                case 1785421873:
                                    break;
                                case 1785421876:
                                    break;
                                case 1798172390:
                                    break;
                                case 2119412532:
                                    break;
                            }
                    }
                    A0d = z;
                    A0e = true;
                }
            }
        }
        return A0d;
    }

    @Override // p000X.AbstractC50896Oga
    public void A0b() {
        this.A01 = 0;
        this.A05 = SystemClock.elapsedRealtime();
        this.A08 = SystemClock.elapsedRealtime() * 1000;
        this.A0A = 0L;
        this.A04 = 0;
        this.A0a.A04();
    }

    @Override // p000X.AbstractC50896Oga
    public void A0c() {
        this.A07 = -9223372036854775807L;
        int i = this.A01;
        if (i > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.A0b.A00(i, jElapsedRealtime - this.A05);
            this.A01 = 0;
            this.A05 = jElapsedRealtime;
        }
        if (this.A04 != 0) {
            C6KT c6kt = this.A0b;
            Handler handler = c6kt.A00;
            if (handler != null) {
                handler.post(new RLL(c6kt));
            }
            this.A0A = 0L;
            this.A04 = 0;
        }
        this.A0a.A05();
    }

    @Override // p000X.AbstractC51441OtO, p000X.AbstractC50896Oga
    public void A0e() {
        try {
            super.A0e();
            PlaceholderSurface placeholderSurface = this.A0F;
            if (placeholderSurface != null) {
                if (this.A0B == placeholderSurface) {
                    this.A0B = null;
                }
                placeholderSurface.release();
                this.A0F = null;
            }
        } catch (Throwable th) {
            PlaceholderSurface placeholderSurface2 = this.A0F;
            if (placeholderSurface2 != null) {
                if (this.A0B == placeholderSurface2) {
                    this.A0B = null;
                }
                placeholderSurface2.release();
                this.A0F = null;
            }
            throw th;
        }
    }

    @Override // p000X.AbstractC51441OtO, p000X.AbstractC50896Oga
    public void A0f() {
        this.A0D = null;
        A05(this);
        this.A0K = false;
        this.A0E = null;
        try {
            super.A0f();
        } finally {
            C6KT c6kt = this.A0b;
            c6kt.A03(((AbstractC51441OtO) this).A0D);
            if (!AbstractC116625dy.A02(EnumC116615dx.A1e)) {
                c6kt.A02(C6KV.A03);
            }
        }
    }

    @Override // p000X.AbstractC51441OtO, p000X.AbstractC50896Oga
    public void A0g(long j, boolean z) throws Exception {
        super.A0g(j, z);
        A05(this);
        C6KO c6ko = this.A0a;
        c6ko.A02 = 0L;
        c6ko.A03 = -1L;
        c6ko.A04 = -1L;
        long jA0I = -9223372036854775807L;
        this.A0S = -9223372036854775807L;
        this.A06 = -9223372036854775807L;
        if (z) {
            long j2 = this.A0X;
            jA0I = AbstractC50896Oga.A0I((j2 > 0L ? 1 : (j2 == 0L ? 0 : -1)), j2);
        }
        this.A07 = jA0I;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
    @Override // p000X.AbstractC51441OtO, p000X.AbstractC50896Oga
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0h(boolean z, boolean z2) {
        boolean z3;
        super.A0h(z, z2);
        boolean z4 = A0a().A00;
        if (z4) {
            z3 = this.A03 != 0;
        }
        AbstractC116205dI.A06(z3);
        if (this.A0Q != z4) {
            this.A0Q = z4;
            A0n();
        }
        C6KT c6kt = this.A0b;
        C6P2 c6p2 = ((AbstractC51441OtO) this).A0D;
        Handler handler = c6kt.A00;
        if (handler != null) {
            handler.post(new C6P3(c6p2, c6kt));
        }
        this.A0N = z2;
        this.A0O = false;
    }

    @Override // p000X.AbstractC51441OtO
    public C53583QPp A0k(C132756Mc c132756Mc, C132756Mc c132756Mc2, C116975eZ c116975eZ) {
        C53583QPp c53583QPpA05 = c116975eZ.A05(c132756Mc, c132756Mc2);
        int i = c53583QPpA05.A00;
        int i2 = c132756Mc2.A0Q;
        C52517Pok c52517Pok = this.A0U;
        if (i2 > c52517Pok.A02 || c132756Mc2.A0D > c52517Pok.A00) {
            i |= 256;
        }
        if (A02(c132756Mc2, c116975eZ) > this.A0U.A01) {
            i |= 64;
        }
        return new C53583QPp(c132756Mc, c132756Mc2, c116975eZ.A03, i != 0 ? 0 : c53583QPpA05.A01, i);
    }

    @Override // p000X.AbstractC51441OtO
    public C53583QPp A0l(C6KH c6kh) throws Exception {
        C53583QPp c53583QPpA0l = super.A0l(c6kh);
        this.A0b.A01(c6kh.A00, c53583QPpA0l);
        return c53583QPpA0l;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x014d  */
    @Override // p000X.AbstractC51441OtO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6PI A0m(MediaCrypto mediaCrypto, C132756Mc c132756Mc, C116975eZ c116975eZ, float f) throws Throwable {
        Pair pairA00;
        int iA01;
        PlaceholderSurface placeholderSurface = this.A0F;
        if (placeholderSurface != null && placeholderSurface.A01 != c116975eZ.A06) {
            if (this.A0B == placeholderSurface) {
                this.A0B = null;
            }
            placeholderSurface.release();
            this.A0F = null;
        }
        String str = c116975eZ.A01;
        C132756Mc[] c132756McArr = ((AbstractC50896Oga) this).A09;
        if (c132756McArr == null) {
            AbstractC116205dI.A01(c132756McArr);
            throw C0RU.createAndThrow();
        }
        int iMax = c132756Mc.A0Q;
        int iMax2 = c132756Mc.A0D;
        int iA02 = A02(c132756Mc, c116975eZ);
        int length = c132756McArr.length;
        if (length != 1) {
            boolean z = false;
            for (int i = 0; i < length; i++) {
                C132756Mc c132756McA0O = c132756McArr[i];
                C133286Oe c133286Oe = c132756Mc.A0S;
                if (c133286Oe != null && c132756McA0O.A0S == null) {
                    C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c132756McA0O);
                    c133136NoA0N.A0Q = c133286Oe;
                    c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0N);
                }
                if (c116975eZ.A05(c132756Mc, c132756McA0O).A01 != 0) {
                    int i2 = c132756McA0O.A0Q;
                    if (i2 != -1) {
                        boolean z2 = c132756McA0O.A0D == -1;
                        z |= z2;
                        iMax = Math.max(iMax, i2);
                        iMax2 = Math.max(iMax2, c132756McA0O.A0D);
                        iA02 = Math.max(iA02, A02(c132756McA0O, c116975eZ));
                    }
                }
            }
            if (z) {
                AbstractC116545dq.A04("MCVR3", AbstractC10760Rg.A0C(iMax, iMax2, AbstractC93724aA.A00(833), "x"));
                int i3 = iMax;
                int i4 = 0;
                boolean z3 = false;
                int i5 = iMax2;
                if (iMax2 > iMax) {
                    z3 = true;
                    i3 = iMax2;
                    i5 = iMax;
                }
                float f2 = i5 / i3;
                int[] iArr = A0f;
                while (true) {
                    int i6 = iArr[i4];
                    int i7 = (int) (i6 * f2);
                    if (i6 <= i3 || i7 <= i5) {
                        break;
                    }
                    int i8 = i7;
                    if (!z3) {
                        i8 = i6;
                        i6 = i7;
                    }
                    Point pointA04 = c116975eZ.A04(i8, i6);
                    if (c116975eZ.A09(pointA04.x, pointA04.y, c132756Mc.A01)) {
                        iMax = Math.max(iMax, pointA04.x);
                        iMax2 = Math.max(iMax2, pointA04.y);
                        C133136No c133136NoA0N2 = AbstractC50863Ofy.A0N(c132756Mc);
                        c133136NoA0N2.A0O = iMax;
                        c133136NoA0N2.A0B = iMax2;
                        iA02 = Math.max(iA02, A01(AbstractC50863Ofy.A0O(c133136NoA0N2), c116975eZ));
                        AbstractC116545dq.A04("MCVR3", AbstractC10760Rg.A0C(iMax, iMax2, AbstractC93724aA.A00(620), "x"));
                        break;
                    }
                    i4++;
                    if (i4 >= 9) {
                        break;
                    }
                }
            }
        } else if (iA02 != -1 && (iA01 = A01(c132756Mc, c116975eZ)) != -1) {
            iA02 = Math.min((int) (iA02 * 1.5f), iA01);
        }
        C52517Pok c52517Pok = new C52517Pok();
        c52517Pok.A02 = iMax;
        c52517Pok.A00 = iMax2;
        c52517Pok.A01 = iA02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0U = c52517Pok;
        boolean z4 = this.A0c;
        int i9 = this.A0Q ? this.A03 : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger(Property.ICON_TEXT_FIT_WIDTH, iMax);
        mediaFormat.setInteger(Property.ICON_TEXT_FIT_HEIGHT, iMax2);
        C6PG.A02(mediaFormat, c132756Mc.A0c);
        float f3 = c132756Mc.A01;
        if (f3 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f3);
        }
        C6PG.A01(mediaFormat, "rotation-degrees", c132756Mc.A0K);
        C6PG.A00(mediaFormat, c132756Mc.A0S);
        if ("video/dolby-vision".equals(c132756Mc.A0b) && (pairA00 = C116805eG.A00(c132756Mc)) != null) {
            C6PG.A01(mediaFormat, "profile", AbstractC50864Ofz.A07(pairA00));
        }
        mediaFormat.setInteger("max-width", c52517Pok.A02);
        mediaFormat.setInteger("max-height", c52517Pok.A00);
        C6PG.A01(mediaFormat, "max-input-size", c52517Pok.A01);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if (z4) {
            mediaFormat.setInteger(AbstractC93724aA.A00(1423), 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i9 != 0) {
            mediaFormat.setFeatureEnabled(AbstractC93724aA.A00(1666), true);
            mediaFormat.setInteger(AbstractC93724aA.A00(971), i9);
        }
        Surface surface = this.A0B;
        Surface surface2 = surface;
        if (surface == null) {
            if (!A13(c116975eZ)) {
                throw AbstractC50863Ofy.A0g();
            }
            PlaceholderSurface placeholderSurface2 = this.A0F;
            PlaceholderSurface placeholderSurface3 = placeholderSurface2;
            if (placeholderSurface2 == null) {
                PlaceholderSurface placeholderSurfaceA00 = PlaceholderSurface.A00(c116975eZ.A06);
                this.A0F = placeholderSurfaceA00;
                placeholderSurface3 = placeholderSurfaceA00;
            }
            this.A0B = placeholderSurface3;
            surface2 = placeholderSurface3;
        }
        return new C6PI(mediaCrypto, mediaFormat, surface2, c132756Mc, c116975eZ);
    }

    @Override // p000X.AbstractC51441OtO
    public void A0q() {
        super.A0q();
        this.A00 = 0;
    }

    @Override // p000X.AbstractC51441OtO
    public void A0s(long j) {
        super.A0s(j);
        if (this.A0Q) {
            return;
        }
        this.A00--;
    }

    @Override // p000X.AbstractC51441OtO
    public void A0u(MediaFormat mediaFormat, C132756Mc c132756Mc) {
        int integer;
        int integer2;
        InterfaceC56015RuL interfaceC56015RuL = super.A0I;
        if (interfaceC56015RuL != null) {
            interfaceC56015RuL.D6W(this.A02);
        }
        if (this.A0Q) {
            integer = c132756Mc.A0Q;
            integer2 = c132756Mc.A0D;
        } else {
            AbstractC116205dI.A01(mediaFormat);
            if (mediaFormat.containsKey(MediaCodecVideoDecoder.FORMAT_KEY_CROP_RIGHT) && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey(MediaCodecVideoDecoder.FORMAT_KEY_CROP_BOTTOM) && mediaFormat.containsKey("crop-top")) {
                integer = (mediaFormat.getInteger(MediaCodecVideoDecoder.FORMAT_KEY_CROP_RIGHT) - mediaFormat.getInteger("crop-left")) + 1;
                integer2 = (mediaFormat.getInteger(MediaCodecVideoDecoder.FORMAT_KEY_CROP_BOTTOM) - mediaFormat.getInteger("crop-top")) + 1;
            } else {
                integer = mediaFormat.getInteger(Property.ICON_TEXT_FIT_WIDTH);
                integer2 = mediaFormat.getInteger(Property.ICON_TEXT_FIT_HEIGHT);
            }
        }
        float f = c132756Mc.A02;
        int i = c132756Mc.A0K;
        if (i == 90 || i == 270) {
            f = 1.0f / f;
            int i2 = integer2;
            integer2 = integer;
            integer = i2;
        }
        this.A0C = new C6KV(integer, integer2, f);
        this.A0a.A06(c132756Mc.A01);
    }

    @Override // p000X.AbstractC51441OtO
    public void A0v(C6KI c6ki) {
        if (this.A0V) {
            ByteBuffer byteBuffer = c6ki.A02;
            AbstractC116205dI.A01(byteBuffer);
            if (byteBuffer.remaining() >= 7) {
                byte b = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                byteBuffer.position(0);
                if (b == -75 && s == 60 && s2 == 1 && b2 == 4) {
                    if (b3 == 0 || b3 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        InterfaceC56015RuL interfaceC56015RuL = super.A0I;
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putByteArray(AbstractC93724aA.A00(1187), bArr);
                        interfaceC56015RuL.D2W(bundleA0G);
                    }
                }
            }
        }
    }

    @Override // p000X.AbstractC51441OtO
    public void A0w(C6KI c6ki) {
        if (this.A0Q) {
            return;
        }
        this.A00++;
    }

    @Override // p000X.AbstractC51441OtO
    public void A0x(C6PI c6pi, String str, long j, long j2) {
        C6KT c6kt = this.A0b;
        Handler handler = c6kt.A00;
        if (handler != null) {
            handler.post(new RunnableC51104OkA(c6kt, str, j2));
        }
        this.A0J = A07(str);
        C116975eZ c116975eZ = super.A0J;
        AbstractC116205dI.A01(c116975eZ);
        this.A0V = c116975eZ.A06();
        if (this.A0Q) {
            InterfaceC56015RuL interfaceC56015RuL = super.A0I;
            AbstractC116205dI.A01(interfaceC56015RuL);
            this.A0E = new C54140Qq3(interfaceC56015RuL, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005f, code lost:
    
        if (r0 < (-30000)) goto L20;
     */
    @Override // p000X.AbstractC51441OtO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C132756Mc c132756Mc, InterfaceC56015RuL interfaceC56015RuL, ByteBuffer byteBuffer, int i, int i2, int i3, long j, long j2, long j3, boolean z, boolean z2) throws Exception {
        int iA0X;
        AbstractC116205dI.A01(interfaceC56015RuL);
        if (this.A06 == -9223372036854775807L) {
            this.A06 = j;
        }
        if (j3 != this.A0S) {
            this.A0a.A07(j3);
            this.A0S = j3;
        }
        long j4 = super.A0L.A01;
        long j5 = j3 - j4;
        if (z && !z2) {
            A04(interfaceC56015RuL, i);
            return true;
        }
        int i4 = ((AbstractC50896Oga) this).A01;
        boolean zA1P = AnonymousClass001.A1P(i4, 2);
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long j6 = (long) ((j3 - j) / ((AbstractC51441OtO) this).A00);
        if (zA1P) {
            j6 -= jElapsedRealtime - j2;
        }
        if (this.A0B != this.A0F) {
            boolean zA1P2 = AnonymousClass001.A1P(i4, 2);
            boolean z3 = this.A0O ? !this.A0P : zA1P2 || this.A0N;
            long jElapsedRealtime2 = (SystemClock.elapsedRealtime() * 1000) - this.A08;
            if (this.A07 != -9223372036854775807L || j < j4 || (!z3 && (!zA1P2 || j6 >= -30000 || jElapsedRealtime2 <= 100000))) {
                if (zA1P && j != this.A06) {
                    long jNanoTime = System.nanoTime();
                    long jA03 = this.A0a.A03((j6 * 1000) + jNanoTime);
                    j6 = (jA03 - jNanoTime) / 1000;
                    boolean zA1N = AnonymousClass001.A1N((this.A07 > (-9223372036854775807L) ? 1 : (this.A07 == (-9223372036854775807L) ? 0 : -1)));
                    if (j6 < -500000 && !z2 && (iA0X = A0X(j)) != 0) {
                        C6P2 c6p2 = ((AbstractC51441OtO) this).A0D;
                        if (zA1N) {
                            c6p2.A0A += iA0X;
                            c6p2.A0B += this.A00;
                        } else {
                            c6p2.A06++;
                            A11(iA0X, this.A00);
                        }
                        if (AbstractC51441OtO.A09(this)) {
                            A0r();
                        }
                    } else if (j6 >= -30000 || z2) {
                        if (j6 < 50000) {
                            if (jA03 == this.A0T) {
                                A04(interfaceC56015RuL, i);
                            } else {
                                InterfaceC161827hk interfaceC161827hk = this.A0G;
                                if (interfaceC161827hk != null) {
                                    interfaceC161827hk.Cda(((AbstractC51441OtO) this).A09, c132756Mc, j5, jA03);
                                }
                                A12(interfaceC56015RuL, i, j5, jA03);
                            }
                            C6P2 c6p22 = ((AbstractC51441OtO) this).A0D;
                            c6p22.A0F += j6;
                            c6p22.A0D++;
                            this.A0A += j6;
                            this.A04++;
                            this.A0T = jA03;
                            return true;
                        }
                    } else if (zA1N) {
                        A04(interfaceC56015RuL, i);
                    } else {
                        AbstractC115865ce.A01(AbstractC93724aA.A00(1115));
                        interfaceC56015RuL.Cmy(i);
                        AbstractC115865ce.A00();
                        A11(0, 1);
                    }
                }
                return false;
            }
            long jNanoTime2 = System.nanoTime();
            InterfaceC161827hk interfaceC161827hk2 = this.A0G;
            if (interfaceC161827hk2 != null) {
                interfaceC161827hk2.Cda(((AbstractC51441OtO) this).A09, c132756Mc, j5, jNanoTime2);
            }
            A12(interfaceC56015RuL, i, j5, jNanoTime2);
        }
        C6P2 c6p23 = ((AbstractC51441OtO) this).A0D;
        c6p23.A0F += j6;
        c6p23.A0D++;
        this.A0A += j6;
        this.A04++;
        return true;
    }

    @Override // p000X.AbstractC51441OtO
    public boolean A10(C116975eZ c116975eZ) {
        Surface surface = this.A0B;
        return (surface != null && (this.A0H || surface.isValid())) || A13(c116975eZ);
    }

    public void A11(int i, int i2) {
        C6P2 c6p2 = ((AbstractC51441OtO) this).A0D;
        c6p2.A05 += i;
        int i3 = i + i2;
        c6p2.A04 += i3;
        int i4 = this.A01 + i3;
        this.A01 = i4;
        int i5 = this.A0R + i3;
        this.A0R = i5;
        c6p2.A07 = Math.max(i5, c6p2.A07);
        int i6 = this.A0W;
        if (i6 <= 0 || i4 < i6) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.A0b.A00(i4, jElapsedRealtime - this.A05);
        this.A01 = 0;
        this.A05 = jElapsedRealtime;
    }

    public void A12(InterfaceC56015RuL interfaceC56015RuL, int i, long j, long j2) {
        AbstractC115865ce.A01("releaseOutputBuffer");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        interfaceC56015RuL.Cmu(i, j2);
        ((AbstractC51441OtO) this).A08 += AbstractC50863Ofy.A0I(jElapsedRealtime);
        AbstractC115865ce.A00();
        ((AbstractC51441OtO) this).A0D.A09++;
        this.A08 = SystemClock.elapsedRealtime() * 1000;
        C6KV c6kv = this.A0C;
        if (!c6kv.equals(C6KV.A03) && !c6kv.equals(this.A0D)) {
            this.A0D = c6kv;
            this.A0b.A02(c6kv);
        }
        this.A0O = true;
        if (!this.A0P) {
            this.A0P = true;
            this.A0b.A04(this.A0B);
            this.A0K = true;
        }
        C6P2 c6p2 = ((AbstractC51441OtO) this).A0D;
        long j3 = ((AbstractC51441OtO) this).A08;
        int i2 = c6p2.A09;
        c6p2.A01 = i2 == 0 ? -1 : (int) (j3 / i2);
    }

    public boolean A13(C116975eZ c116975eZ) {
        if (!this.A0M || this.A0Q || A07(c116975eZ.A03)) {
            return false;
        }
        return !c116975eZ.A06 || PlaceholderSurface.A01();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0110  */
    @Override // p000X.AbstractC50896Oga, p000X.InterfaceC55597RlK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BQT(int i, Object obj) throws Exception {
        Surface surface;
        Surface surface2;
        Surface surface3;
        if (i != 1) {
            if (i == 7) {
                this.A0G = (InterfaceC161827hk) obj;
                return;
            }
            if (i == 10) {
                int iA01 = AnonymousClass001.A01(obj);
                if (this.A03 != iA01) {
                    this.A03 = iA01;
                    if (this.A0Q) {
                        A0n();
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 4) {
                int iA012 = AnonymousClass001.A01(obj);
                this.A02 = iA012;
                InterfaceC56015RuL interfaceC56015RuL = super.A0I;
                if (interfaceC56015RuL != null) {
                    interfaceC56015RuL.D6W(iA012);
                    return;
                }
                return;
            }
            if (i == 5) {
                C6KO c6ko = this.A0a;
                int iA013 = AnonymousClass001.A01(obj);
                if (c6ko.A01 != iA013) {
                    c6ko.A01 = iA013;
                    C6KO.A02(c6ko, true);
                    return;
                }
                return;
            }
            if (i == 13) {
                AbstractC116205dI.A01(obj);
                Collection collection = (Collection) obj;
                C52693Prl c52693Prl = this.A0Z;
                CopyOnWriteArrayList copyOnWriteArrayList = c52693Prl.A07;
                if (copyOnWriteArrayList == null) {
                    c52693Prl.A07 = new CopyOnWriteArrayList(collection);
                    return;
                } else {
                    copyOnWriteArrayList.clear();
                    c52693Prl.A07.addAll(collection);
                    return;
                }
            }
            if (i == 14) {
                AbstractC116205dI.A01(obj);
                C6MU c6mu = (C6MU) obj;
                if (c6mu.A01 == 0 || c6mu.A00 == 0 || (surface3 = this.A0B) == null) {
                    return;
                }
                C52693Prl c52693Prl2 = this.A0Z;
                Pair pair = c52693Prl2.A01;
                if (pair != null && pair.first.equals(surface3) && c52693Prl2.A01.second.equals(c6mu)) {
                    return;
                }
                c52693Prl2.A01 = Pair.create(surface3, c6mu);
                return;
            }
            return;
        }
        if (obj instanceof Surface) {
            Surface surface4 = (Surface) obj;
            surface = surface4;
            surface2 = surface4;
            if (surface4 == null) {
            }
            boolean zA02 = AbstractC116625dy.A02(EnumC116615dx.A0W);
            if (this.A0B != surface2) {
                if (surface2 == null || surface2 == this.A0F) {
                    return;
                }
                C6KV c6kv = this.A0D;
                if (c6kv != null) {
                    this.A0b.A02(c6kv);
                }
                if (this.A0K) {
                    this.A0b.A04(this.A0B);
                    return;
                }
                return;
            }
            this.A0B = surface2;
            this.A09 = SystemClock.elapsedRealtime();
            C6KO c6ko2 = this.A0a;
            Surface surface5 = surface2;
            if (surface2 instanceof PlaceholderSurface) {
                surface5 = null;
            }
            if (c6ko2.A07 != surface5) {
                C6KO.A01(c6ko2);
                c6ko2.A07 = surface5;
                C6KO.A02(c6ko2, true);
            }
            boolean z = false;
            this.A0K = false;
            int i2 = ((AbstractC50896Oga) this).A01;
            if (this.A0L && BaO()) {
                z = true;
            }
            InterfaceC56015RuL interfaceC56015RuL2 = super.A0I;
            if (interfaceC56015RuL2 == null) {
                if (surface2 != null) {
                    if (surface2 != this.A0F) {
                        C6KV c6kv2 = this.A0D;
                        if (c6kv2 != null) {
                            this.A0b.A02(c6kv2);
                        }
                        A05(this);
                        if (i2 == 2 || z) {
                            long j = this.A0X;
                            this.A07 = AbstractC50896Oga.A0I((j > 0L ? 1 : (j == 0L ? 0 : -1)), j);
                            return;
                        }
                        return;
                    }
                }
            } else if (surface2 == null || this.A0J) {
                A0n();
                A0r();
                if (surface2 != null) {
                }
            } else {
                if (zA02) {
                    try {
                        interfaceC56015RuL2.D2P(surface2);
                    } catch (IllegalStateException unused) {
                        A0n();
                        A0r();
                    }
                } else {
                    interfaceC56015RuL2.D2P(surface2);
                }
                if (surface2 != this.A0F) {
                }
            }
            this.A0D = null;
            A05(this);
            return;
        }
        surface = null;
        PlaceholderSurface placeholderSurface = this.A0F;
        if (placeholderSurface != null) {
            surface2 = placeholderSurface;
        } else {
            C116975eZ c116975eZ = super.A0J;
            surface2 = surface;
            if (c116975eZ != null) {
                surface2 = surface;
                if (A13(c116975eZ)) {
                    PlaceholderSurface placeholderSurfaceA00 = PlaceholderSurface.A00(c116975eZ.A06);
                    this.A0F = placeholderSurfaceA00;
                    surface2 = placeholderSurfaceA00;
                }
            }
        }
        boolean zA022 = AbstractC116625dy.A02(EnumC116615dx.A0W);
        if (this.A0B != surface2) {
        }
    }

    @Override // p000X.InterfaceC56110RwA
    public boolean BX2() {
        return super.A0Y;
    }

    @Override // p000X.AbstractC51441OtO, p000X.InterfaceC56110RwA
    public boolean BaO() {
        PlaceholderSurface placeholderSurface;
        PlaceholderSurface placeholderSurface2;
        if (super.BaO() && !this.A0P && (((placeholderSurface2 = this.A0F) == null || this.A0B != placeholderSurface2) && super.A0I != null && !this.A0Q)) {
            ((AbstractC50896Oga) this).A07 = C0RG.A0Y;
        }
        if (!super.BaO() || (!this.A0P && (((placeholderSurface = this.A0F) == null || this.A0B != placeholderSurface) && super.A0I != null && !this.A0Q))) {
            long j = this.A07;
            if (j != -9223372036854775807L) {
                if (SystemClock.elapsedRealtime() >= j) {
                    this.A07 = -9223372036854775807L;
                }
            }
            return false;
        }
        this.A07 = -9223372036854775807L;
        return true;
    }

    @Override // p000X.AbstractC51441OtO, p000X.InterfaceC56110RwA
    public void Cpp(long j, long j2) throws Exception {
        super.Cpp(j, j2);
    }

    @Override // p000X.AbstractC51441OtO, p000X.AbstractC50896Oga, p000X.InterfaceC56110RwA
    public void D30(float f, float f2) throws Exception {
        super.D30(f, f2);
        C6KO c6ko = this.A0a;
        c6ko.A00 = f;
        c6ko.A02 = 0L;
        c6ko.A03 = -1L;
        c6ko.A04 = -1L;
        C6KO.A02(c6ko, false);
    }
}
