package p000X;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.MediaCodecInfo;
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
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import org.webrtc.legacy.MediaCodecVideoDecoder;

@Deprecated
/* renamed from: X.6KG */
/* loaded from: classes4.dex */
public class C6KG extends AbstractC50901Ogf {
    public static boolean A0z;
    public static boolean A10;
    public static final int[] A11 = {1920, 1600, 1440, 1280, AppLinksTransportProvider.DATAX_OUTGOING_MTU, 854, HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT, 540, 480};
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
    public C54139Qq2 A0D;
    public PlaceholderSurface A0E;
    public InterfaceC161827hk A0F;
    public boolean A0G;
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
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public int A0V;
    public int A0W;
    public int A0X;
    public long A0Y;
    public long A0Z;
    public long A0a;
    public long A0b;
    public C6KV A0c;
    public C152427Az A0d;
    public InterfaceC162847jU A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;
    public final Context A0n;
    public final C6KO A0o;
    public final C6KT A0p;
    public final int A0q;
    public final int A0r;
    public final int A0s;
    public final long A0t;
    public final C6KU A0u;
    public final C6KW A0v;
    public final boolean A0w;
    public final boolean A0x;
    public final boolean A0y;

    /* JADX WARN: Removed duplicated region for block: B:19:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6KG(Context context, Handler handler, InterfaceC55601RlO interfaceC55601RlO, C6KA c6ka, InterfaceC161257gp interfaceC161257gp, InterfaceC162847jU interfaceC162847jU, C6KE c6ke, C6K7 c6k7, Object obj, int i, int i2, int i3, int i4, int i5, long j, boolean z) {
        boolean z2;
        super(interfaceC55601RlO, c6ka, c6ke, c6k7, obj, 30.0f, 2, i3, i4, true, z);
        this.A0P = true;
        this.A0G = true;
        this.A0O = false;
        this.A0h = false;
        this.A0l = false;
        this.A0U = false;
        this.A0K = false;
        this.A0J = false;
        this.A0T = false;
        this.A0i = false;
        this.A0Z = -9223372036854775807L;
        this.A0I = false;
        this.A0L = false;
        this.A0N = false;
        this.A0k = false;
        this.A0j = false;
        this.A0x = AbstractC116625dy.A02(EnumC116615dx.A1w);
        this.A0y = AbstractC116625dy.A02(EnumC116615dx.A1z);
        this.A0h = AbstractC116625dy.A02(EnumC116615dx.A0E);
        this.A0l = AbstractC116625dy.A02(EnumC116615dx.A1q);
        this.A0k = AbstractC116625dy.A02(EnumC116615dx.A0v);
        this.A0j = AbstractC116625dy.A02(EnumC116615dx.A1d);
        this.A0t = j;
        this.A0q = i;
        this.A0r = i2;
        Context applicationContext = context.getApplicationContext();
        this.A0n = applicationContext;
        this.A0s = i5;
        this.A0e = interfaceC162847jU;
        C6KO c6ko = new C6KO(applicationContext);
        this.A0o = c6ko;
        this.A0p = new C6KT(handler, interfaceC161257gp);
        this.A0u = new C6KU(this, c6ko);
        this.A0w = "NVIDIA".equals(Util.A03);
        if (Util.A00 == 29) {
            z2 = Util.A04.startsWith("Pixel ");
        }
        this.A0g = z2;
        this.A07 = -9223372036854775807L;
        this.A0W = 1;
        this.A0c = C6KV.A03;
        this.A0X = 0;
        this.A0L = AbstractC116625dy.A02(EnumC116615dx.A1P);
        this.A0N = AbstractC116625dy.A02(EnumC116615dx.A1R);
        this.A0U = AbstractC116625dy.A02(EnumC116615dx.A0F);
        this.A0i = AbstractC116625dy.A02(EnumC116615dx.A0J);
        this.A0K = AbstractC116625dy.A02(EnumC116615dx.A12);
        this.A0J = AbstractC116625dy.A02(EnumC116615dx.A11);
        this.A0C = null;
        this.A0v = new C6KW(handler, interfaceC161257gp instanceof C6K2 ? (C6K2) interfaceC161257gp : null);
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x00aa A[EDGE_INSN: B:136:0x00a7->B:137:0x00aa BREAK  A[LOOP:0: B:132:0x0095->B:169:0x011d], PHI: r6 r10 r11
      0x00aa: PHI (r6v9 X.5eZ) = (r6v2 X.5eZ), (r6v10 X.5eZ) binds: [B:171:0x0123, B:136:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x00aa: PHI (r10v2 boolean) = (r10v0 boolean), (r10v3 boolean) binds: [B:171:0x0123, B:136:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x00aa: PHI (r11v2 boolean) = (r11v0 boolean), (r11v3 boolean) binds: [B:171:0x0123, B:136:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(Context context, C132756Mc c132756Mc, C6KA c6ka, InterfaceC162847jU interfaceC162847jU, boolean z, boolean z2) {
        List listA03;
        boolean z3;
        int i;
        int i2;
        boolean zA02 = AbstractC116625dy.A02(EnumC116615dx.A0r);
        String str = c132756Mc.A0b;
        int i3 = 0;
        if (AbstractC116985ea.A09(str)) {
            boolean z4 = c132756Mc.A0T != null;
            listA03 = A03(context, c132756Mc, c6ka, z4, false);
            if (listA03.isEmpty() && z) {
                listA03 = AnonymousClass001.A0t();
                String strA02 = C116805eG.A02(c132756Mc);
                if (strA02 != null) {
                    List listAis = c6ka.Ais(strA02, false, false);
                    if ("video/dolby-vision".equals(str) && !listAis.isEmpty()) {
                        listA03 = listAis;
                    }
                }
            }
            if (z4 && listA03.isEmpty()) {
                listA03 = A03(context, c132756Mc, c6ka, false, false);
            }
            if (listA03.isEmpty()) {
                if (!zA02) {
                    return 129;
                }
                A09(c132756Mc, c6ka, interfaceC162847jU, listA03, 129, z);
                return 129;
            }
            int i4 = c132756Mc.A07;
            if (i4 == 0 || i4 == 2) {
                C116975eZ c116975eZ = (C116975eZ) listA03.get(0);
                boolean zA0A = c116975eZ.A0A(c132756Mc);
                if (zA0A || z2) {
                    z3 = true;
                    int i5 = zA0A ? 4 : 3;
                    int i6 = c116975eZ.A0B(c132756Mc) ? 16 : 8;
                    int i7 = c116975eZ.A05 ? 64 : 0;
                    if (AbstractC116625dy.A02(EnumC116615dx.A1Y)) {
                        i7 = 0;
                    }
                    i = z3 ? 128 : 0;
                    if ("video/dolby-vision".equals(str) && !A0E(context)) {
                        i = 256;
                    }
                    if (AbstractC116625dy.A02(EnumC116615dx.A1a)) {
                        i = 0;
                    }
                    if (zA0A) {
                        List listA032 = A03(context, c132756Mc, c6ka, z4, true);
                        if (!listA032.isEmpty()) {
                            C116975eZ c116975eZ2 = (C116975eZ) C116805eG.A03(c132756Mc, listA032).get(0);
                            if (c116975eZ2.A0A(c132756Mc) && c116975eZ2.A0B(c132756Mc)) {
                                i3 = 32;
                            }
                        }
                    }
                    if (zA02) {
                        A09(c132756Mc, c6ka, interfaceC162847jU, listA03, i5 | i6 | i3 | i7 | i, z);
                    }
                    i3 = i5 | i6 | i3 | i7;
                } else {
                    for (int i8 = 1; i8 < listA03.size(); i8++) {
                        C116975eZ c116975eZ3 = (C116975eZ) listA03.get(i8);
                        if (c116975eZ3.A0A(c132756Mc)) {
                            c116975eZ = c116975eZ3;
                            zA0A = true;
                            z3 = false;
                            break;
                        }
                    }
                    z3 = true;
                    if (zA0A) {
                    }
                    if (c116975eZ.A0B(c132756Mc)) {
                    }
                    if (c116975eZ.A05) {
                    }
                    if (AbstractC116625dy.A02(EnumC116615dx.A1Y)) {
                    }
                    if (z3) {
                    }
                    if ("video/dolby-vision".equals(str)) {
                        i = 256;
                    }
                    if (AbstractC116625dy.A02(EnumC116615dx.A1a)) {
                    }
                    if (zA0A) {
                    }
                    if (zA02) {
                    }
                    i3 = i5 | i6 | i3 | i7;
                }
            } else {
                i3 = 2;
                if (zA02) {
                    i2 = 130;
                    A09(c132756Mc, c6ka, interfaceC162847jU, listA03, i2, z);
                }
                i = 128;
            }
        } else {
            if (zA02) {
                i2 = 128;
                listA03 = AnonymousClass001.A0t();
                A09(c132756Mc, c6ka, interfaceC162847jU, listA03, i2, z);
            }
            i = 128;
        }
        return i3 | i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x00aa, code lost:
    
        if (p000X.AbstractC116625dy.A02(p000X.EnumC116615dx.A0P) != false) goto L100;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A01(C132756Mc c132756Mc, C116975eZ c116975eZ) {
        String str;
        int i;
        int i2;
        int i3;
        int iA01;
        int i4 = c132756Mc.A0Q;
        int i5 = c132756Mc.A0D;
        if (i4 != -1 && i5 != -1) {
            String str2 = c132756Mc.A0b;
            if ("video/dolby-vision".equals(str2)) {
                Pair pairA00 = C116805eG.A00(c132756Mc);
                str2 = (pairA00 == null || !((iA01 = AnonymousClass001.A01(pairA00.first)) == 512 || iA01 == 1 || iA01 == 2)) ? "video/hevc" : "video/avc";
            }
            switch (str2.hashCode()) {
                case -1664118616:
                    str = "video/3gpp";
                    if (!str2.equals(str)) {
                    }
                    i = i4 * i5;
                    i2 = i * 3;
                    i3 = 4;
                    break;
                case -1662735862:
                    if (str2.equals("video/av01")) {
                        break;
                    }
                    break;
                case -1662541442:
                    if (str2.equals("video/hevc")) {
                        break;
                    }
                    break;
                case 1187890754:
                    str = "video/mp4v-es";
                    if (!str2.equals(str)) {
                    }
                    i = i4 * i5;
                    i2 = i * 3;
                    i3 = 4;
                    break;
                case 1331836730:
                    if (str2.equals("video/avc")) {
                        String str3 = Util.A04;
                        if (!"BRAVIA 4K 2015".equals(str3)) {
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
                    if (!str2.equals(str)) {
                    }
                    i = i4 * i5;
                    i2 = i * 3;
                    i3 = 4;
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
            length += ((byte[]) list.get(i2)).length;
        }
        return i + length;
    }

    public static List A03(Context context, C132756Mc c132756Mc, C6KA c6ka, boolean z, boolean z2) {
        String str = c132756Mc.A0b;
        if (str == null) {
            return ImmutableList.m410of();
        }
        if ("video/dolby-vision".equals(str) && !A0E(context)) {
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
        builder.addAll(listM410of2);
        return builder.build();
    }

    private void A04() {
        InterfaceC56015RuL interfaceC56015RuL;
        this.A0S = false;
        if (!this.A0m || (interfaceC56015RuL = super.A0I) == null) {
            return;
        }
        this.A0D = new C54139Qq2(interfaceC56015RuL, this);
    }

    private void A05() {
        int i;
        int i2 = this.A0r;
        if (i2 > 0 && (i = this.A0V) > 0 && i >= i2) {
            this.A0v.A01(i, SystemClock.elapsedRealtime() - this.A0Y);
        }
        this.A0V = 0;
        this.A0Y = SystemClock.elapsedRealtime();
    }

    private void A06() {
        long j = this.A0t;
        this.A07 = j > 0 ? SystemClock.elapsedRealtime() + j : -9223372036854775807L;
    }

    private void A07(int i, int i2) {
        C6P2 c6p2 = ((AbstractC50901Ogf) this).A0E;
        c6p2.A05 += i;
        int i3 = i + i2;
        c6p2.A04 += i3;
        int i4 = this.A01 + i3;
        this.A01 = i4;
        int i5 = this.A0V + i3;
        this.A0V = i5;
        c6p2.A07 = Math.max(i5, c6p2.A07);
        int i6 = this.A0q;
        if (i6 <= 0 || i4 < i6) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.A0p.A00(i4, jElapsedRealtime - this.A05);
        this.A01 = 0;
        this.A05 = jElapsedRealtime;
    }

    private void A08(long j) {
        C6P2 c6p2 = ((AbstractC50901Ogf) this).A0E;
        c6p2.A0F += j;
        c6p2.A0D++;
        this.A0A += j;
        this.A04++;
    }

    public static void A09(C132756Mc c132756Mc, C6KA c6ka, InterfaceC162847jU interfaceC162847jU, List list, int i, boolean z) {
        try {
            int iA01 = C6NR.A01(c132756Mc, c6ka, z);
            if (iA01 != (i & 63)) {
                List<C116975eZ> listAis = c6ka.Ais(c132756Mc.A0b, AnonymousClass001.A1S(c132756Mc.A0T), false);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("MCR1 returned 0b");
                sbA0k.append(Integer.toBinaryString(iA01));
                sbA0k.append(" and MCR2 returned 0b");
                sbA0k.append(Integer.toBinaryString(i));
                AbstractC93744aC.A1N(c132756Mc, " for ", "\nMCR2 Codecs: \n", sbA0k);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C116975eZ c116975eZ = (C116975eZ) it.next();
                    sbA0k.append("\t");
                    sbA0k.append(c116975eZ.A03);
                    sbA0k.append("\n");
                }
                sbA0k.append("MCR1 Codecs: \n");
                for (C116975eZ c116975eZ2 : listAis) {
                    sbA0k.append("\t");
                    sbA0k.append(c116975eZ2.A03);
                    sbA0k.append("\n");
                }
                String string = sbA0k.toString();
                AbstractC116545dq.A04("MediaCodecVideoRenderer2", string);
                if (interfaceC162847jU != null) {
                    interfaceC162847jU.logWarning(string);
                }
            }
        } catch (C52280Pjn e) {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            AbstractC93744aC.A1N(e, "MCR1 threw an exception", " and MCR2 returned 0b", sbA0k2);
            sbA0k2.append(Integer.toBinaryString(i));
            AbstractC93744aC.A1N(c132756Mc, " for ", "\nMCR2 Codecs: \n", sbA0k2);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                C116975eZ c116975eZ3 = (C116975eZ) it2.next();
                sbA0k2.append("\t");
                sbA0k2.append(c116975eZ3.A03);
                sbA0k2.append("\n");
            }
            String string2 = sbA0k2.toString();
            AbstractC116545dq.A04("MediaCodecVideoRenderer2", string2);
            if (interfaceC162847jU != null) {
                interfaceC162847jU.logWarning(string2);
            }
        }
    }

    private void A0A(InterfaceC56015RuL interfaceC56015RuL, int i) {
        AbstractC115865ce.A01("skipVideoBuffer");
        interfaceC56015RuL.Cmy(i);
        AbstractC115865ce.A00();
        ((AbstractC50901Ogf) this).A0E.A0B++;
    }

    private void A0B(InterfaceC56015RuL interfaceC56015RuL, int i, long j) {
        AbstractC115865ce.A01("releaseOutputBuffer");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        interfaceC56015RuL.Cmu(i, j);
        ((AbstractC50901Ogf) this).A09 += SystemClock.elapsedRealtime() - jElapsedRealtime;
        AbstractC115865ce.A00();
        ((AbstractC50901Ogf) this).A0E.A09++;
        A05();
        this.A08 = SystemClock.elapsedRealtime() * 1000;
        C6KV c6kv = this.A0c;
        if (!c6kv.equals(C6KV.A03) && !c6kv.equals(this.A0C)) {
            this.A0C = c6kv;
            this.A0p.A02(c6kv);
        }
        this.A0R = true;
        if (!this.A0S) {
            this.A0S = true;
            this.A0p.A04(this.A0B);
            this.A0M = true;
        }
        C6P2 c6p2 = ((AbstractC50901Ogf) this).A0E;
        long j2 = ((AbstractC50901Ogf) this).A09;
        int i2 = c6p2.A09;
        c6p2.A01 = i2 == 0 ? -1 : (int) (j2 / i2);
    }

    public static void A0C(StringBuilder sb, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C116975eZ c116975eZ = (C116975eZ) it.next();
            sb.append("\t");
            sb.append(c116975eZ.A03);
            sb.append(":");
            sb.append(c116975eZ.A07 ? "sw" : "hw");
            sb.append(":");
            sb.append(c116975eZ.A05 ? "hwAcc" : "noHwAcc");
            sb.append(":");
            sb.append(c116975eZ.A04 ? "seamless" : "noSeamless");
            sb.append(":");
            AnonymousClass001.A1I(sb, c116975eZ.A06 ? "secure" : "noSecure");
        }
    }

    private boolean A0D() {
        int i = this.A0s;
        if (i > 0) {
            long j = this.A0Z;
            z = j == -9223372036854775807L || SystemClock.elapsedRealtime() - j <= ((long) i);
            if (j == -9223372036854775807L) {
                AbstractC116545dq.A04("MediaCodecVideoRenderer2", "Render output failed");
                this.A0Z = SystemClock.elapsedRealtime();
            }
        }
        return z;
    }

    public static boolean A0E(Context context) {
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

    private boolean A0F(C116975eZ c116975eZ) {
        if (!this.A0P || this.A0m || A0G(c116975eZ.A03)) {
            return false;
        }
        return !c116975eZ.A06 || PlaceholderSurface.A01();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:65:0x0026. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0020 A[Catch: all -> 0x007c, TryCatch #0 {, blocks: (B:58:0x000d, B:60:0x0011, B:62:0x0017, B:63:0x001d, B:75:0x0049, B:91:0x0073, B:64:0x0020, B:65:0x0026, B:87:0x006a, B:92:0x0078), top: B:98:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0G(String str) {
        String str2;
        String str3;
        boolean z;
        String str4;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (C6NR.class) {
            if (!A10) {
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
                    A0z = z;
                    A10 = true;
                }
            }
        }
        return A0z;
    }

    private boolean A0H(boolean z) {
        PlaceholderSurface placeholderSurface;
        PlaceholderSurface placeholderSurface2;
        if (super.BaO() && !this.A0S && (((placeholderSurface2 = this.A0E) == null || this.A0B != placeholderSurface2) && super.A0I != null && !this.A0m)) {
            ((AbstractC50896Oga) this).A07 = C0RG.A0Y;
        }
        if (!super.BaO() || ((this.A0k && this.A0B == null) || !(this.A0S || (((placeholderSurface = this.A0E) != null && this.A0B == placeholderSurface) || super.A0I == null || this.A0m)))) {
            long j = this.A07;
            if (j != -9223372036854775807L) {
                if (SystemClock.elapsedRealtime() >= j) {
                    this.A07 = -9223372036854775807L;
                }
            }
            return false;
        }
        if (!z && !this.A0i) {
            this.A07 = -9223372036854775807L;
        }
        return true;
    }

    @Override // p000X.AbstractC50896Oga
    public void A0b() {
        this.A01 = 0;
        this.A02 = 0;
        this.A03 = 0;
        this.A05 = SystemClock.elapsedRealtime();
        this.A08 = SystemClock.elapsedRealtime() * 1000;
        this.A0A = 0L;
        this.A04 = 0;
        if (this.A0y || this.A0x) {
            this.A0o.A04();
        }
    }

    @Override // p000X.AbstractC50896Oga
    public void A0c() {
        this.A07 = -9223372036854775807L;
        int i = this.A01;
        if (i > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.A0p.A00(i, jElapsedRealtime - this.A05);
            this.A01 = 0;
            this.A05 = jElapsedRealtime;
        }
        A05();
        if (this.A04 != 0) {
            C6KT c6kt = this.A0p;
            Handler handler = c6kt.A00;
            if (handler != null) {
                handler.post(new RLL(c6kt));
            }
            this.A0A = 0L;
            this.A04 = 0;
        }
        if (this.A0y || this.A0x) {
            this.A0o.A05();
        }
    }

    @Override // p000X.AbstractC50901Ogf, p000X.AbstractC50896Oga
    public void A0e() {
        try {
            super.A0e();
            PlaceholderSurface placeholderSurface = this.A0E;
            if (placeholderSurface != null) {
                if (this.A0B == placeholderSurface) {
                    this.A0B = null;
                }
                placeholderSurface.release();
                this.A0E = null;
            }
        } catch (Throwable th) {
            PlaceholderSurface placeholderSurface2 = this.A0E;
            if (placeholderSurface2 != null) {
                if (this.A0B == placeholderSurface2) {
                    this.A0B = null;
                }
                placeholderSurface2.release();
                this.A0E = null;
            }
            throw th;
        }
    }

    @Override // p000X.AbstractC50901Ogf, p000X.AbstractC50896Oga
    public void A0f() {
        this.A0C = null;
        A04();
        this.A0M = false;
        this.A0D = null;
        this.A02 = 0;
        this.A03 = 0;
        try {
            super.A0f();
        } finally {
            C6KT c6kt = this.A0p;
            c6kt.A03(((AbstractC50901Ogf) this).A0E);
            if (!AbstractC116625dy.A02(EnumC116615dx.A1e)) {
                c6kt.A02(C6KV.A03);
            }
        }
    }

    @Override // p000X.AbstractC50901Ogf, p000X.AbstractC50896Oga
    public void A0g(long j, boolean z) {
        super.A0g(j, z);
        A04();
        C6KO c6ko = this.A0o;
        c6ko.A02 = 0L;
        c6ko.A03 = -1L;
        c6ko.A04 = -1L;
        this.A02 = 0;
        this.A03 = 0;
        this.A0a = -9223372036854775807L;
        this.A06 = -9223372036854775807L;
        A05();
        if (z) {
            A06();
        } else {
            this.A07 = -9223372036854775807L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0011  */
    @Override // p000X.AbstractC50901Ogf, p000X.AbstractC50896Oga
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0h(boolean z, boolean z2) {
        boolean z3;
        super.A0h(z, z2);
        boolean z4 = A0a().A00;
        if (z4) {
            z3 = this.A0X != 0;
        }
        AbstractC116205dI.A06(z3);
        if (this.A0m != z4) {
            this.A0m = z4;
            A0q();
        }
        C6KT c6kt = this.A0p;
        C6P2 c6p2 = ((AbstractC50901Ogf) this).A0E;
        Handler handler = c6kt.A00;
        if (handler != null) {
            handler.post(new C6P3(c6p2, c6kt));
        }
        this.A0Q = z2;
        this.A0R = false;
    }

    @Override // p000X.AbstractC50901Ogf
    public float A0j(C132756Mc[] c132756McArr, float f) {
        if (!this.A0j) {
            float fMax = -1.0f;
            for (C132756Mc c132756Mc : c132756McArr) {
                float f2 = c132756Mc.A01;
                if (f2 != -1.0f) {
                    fMax = Math.max(fMax, f2);
                }
            }
            if (fMax != -1.0f) {
                return fMax * f;
            }
        }
        return -1.0f;
    }

    @Override // p000X.AbstractC50901Ogf
    public int A0k(C132756Mc c132756Mc, C6KA c6ka) {
        if (c132756Mc != null && super.A0c && A17(c132756Mc)) {
            return 20;
        }
        return A00(this.A0n, c132756Mc, c6ka, this.A0e, super.A0b, super.A0s);
    }

    @Override // p000X.AbstractC50901Ogf
    public C53583QPp A0l(C132756Mc c132756Mc, C132756Mc c132756Mc2, C116975eZ c116975eZ) {
        int i;
        String str;
        int i2;
        C6K7 c6k7 = this.A0z;
        int i3 = c132756Mc.A0Q;
        int i4 = c132756Mc.A0D;
        int i5 = c132756Mc2.A0Q;
        int i6 = c132756Mc2.A0D;
        if (AbstractC51090Ojr.A02(c6k7, i3, i4, i5, i6)) {
            str = c116975eZ.A03;
            i2 = 0;
            i = 512;
        } else {
            C132756Mc c132756Mc3 = ((AbstractC50901Ogf) this).A0C;
            if (c132756Mc3 != null && super.A0c && A17(c132756Mc3) && c132756Mc.A0b.equals(c132756Mc2.A0b) && c132756Mc.A0K == c132756Mc2.A0K) {
                str = c116975eZ.A03;
                i2 = 3;
                i = 0;
            } else {
                C53583QPp c53583QPpA05 = c116975eZ.A05(c132756Mc, c132756Mc2);
                i = c53583QPpA05.A00;
                C152427Az c152427Az = this.A0d;
                if (i5 > c152427Az.A02 || i6 > c152427Az.A00) {
                    i |= 256;
                }
                if (A02(c132756Mc2, c116975eZ) > this.A0d.A01) {
                    i |= 64;
                }
                str = c116975eZ.A03;
                i2 = i != 0 ? 0 : c53583QPpA05.A01;
            }
        }
        return new C53583QPp(c132756Mc, c132756Mc2, str, i2, i);
    }

    @Override // p000X.AbstractC50901Ogf
    public C53583QPp A0m(C6KH c6kh) {
        C53583QPp c53583QPpA0m = super.A0m(c6kh);
        this.A0p.A01(c6kh.A00, c53583QPpA0m);
        return c53583QPpA0m;
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0188  */
    @Override // p000X.AbstractC50901Ogf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6PI A0n(MediaCrypto mediaCrypto, C132756Mc c132756Mc, C116975eZ c116975eZ, float f) throws Throwable {
        boolean z;
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        Pair pairA00;
        int iA01;
        PlaceholderSurface placeholderSurface = this.A0E;
        if (placeholderSurface != null && placeholderSurface.A01 != c116975eZ.A06) {
            if (this.A0B == placeholderSurface) {
                this.A0B = null;
            }
            placeholderSurface.release();
            this.A0E = null;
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
            boolean z2 = false;
            for (int i = 0; i < length; i++) {
                C132756Mc c132756Mc2 = c132756McArr[i];
                C133286Oe c133286Oe = c132756Mc.A0S;
                if (c133286Oe != null && c132756Mc2.A0S == null) {
                    C133136No c133136No = new C133136No(c132756Mc2);
                    c133136No.A0Q = c133286Oe;
                    c132756Mc2 = new C132756Mc(c133136No);
                }
                if (c116975eZ.A05(c132756Mc, c132756Mc2).A01 != 0) {
                    int i2 = c132756Mc2.A0Q;
                    if (i2 != -1) {
                        boolean z3 = c132756Mc2.A0D == -1;
                        z2 |= z3;
                        iMax = Math.max(iMax, i2);
                        iMax2 = Math.max(iMax2, c132756Mc2.A0D);
                        iA02 = Math.max(iA02, A02(c132756Mc2, c116975eZ));
                    }
                }
            }
            if (z2) {
                AbstractC116545dq.A04("MediaCodecVideoRenderer2", AbstractC10760Rg.A0C(iMax, iMax2, "Resolutions unknown. Codec max resolution: ", "x"));
                int i3 = iMax;
                int i4 = 0;
                boolean z4 = false;
                int i5 = iMax2;
                if (iMax2 > iMax) {
                    z4 = true;
                    i3 = iMax2;
                    i5 = iMax;
                }
                float f2 = i5 / i3;
                int[] iArr = A11;
                while (true) {
                    int i6 = iArr[i4];
                    int i7 = (int) (i6 * f2);
                    if (i6 <= i3 || i7 <= i5) {
                        break;
                    }
                    int i8 = i7;
                    if (!z4) {
                        i8 = i6;
                        i6 = i7;
                    }
                    Point pointA04 = c116975eZ.A04(i8, i6);
                    if (c116975eZ.A09(pointA04.x, pointA04.y, c132756Mc.A01)) {
                        iMax = Math.max(iMax, pointA04.x);
                        iMax2 = Math.max(iMax2, pointA04.y);
                        C133136No c133136No2 = new C133136No(c132756Mc);
                        c133136No2.A0O = iMax;
                        c133136No2.A0B = iMax2;
                        iA02 = Math.max(iA02, A01(new C132756Mc(c133136No2), c116975eZ));
                        AbstractC116545dq.A04("MediaCodecVideoRenderer2", AbstractC10760Rg.A0C(iMax, iMax2, "Codec max resolution adjusted to: ", "x"));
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
        C152427Az c152427Az = new C152427Az(iMax, iMax2, iA02);
        this.A0d = c152427Az;
        boolean z5 = this.A0w;
        boolean z6 = false;
        int i9 = this.A0m ? this.A0X : 0;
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
            C6PG.A01(mediaFormat, "profile", AnonymousClass001.A01(pairA00.first));
        }
        mediaFormat.setInteger("max-width", c152427Az.A02);
        mediaFormat.setInteger("max-height", c152427Az.A00);
        C6PG.A01(mediaFormat, "max-input-size", c152427Az.A01);
        int i10 = Util.A00;
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if (z5) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        C6K7 c6k7 = this.A0z;
        if (c6k7.A01) {
            AbstractC51090Ojr.A01(mediaFormat, c6k7);
        }
        if (i9 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", true);
            mediaFormat.setInteger("audio-session-id", i9);
        }
        if (this.A0B == null) {
            if (!A0F(c116975eZ)) {
                throw new IllegalStateException();
            }
            PlaceholderSurface placeholderSurfaceA00 = this.A0E;
            if (placeholderSurfaceA00 == null) {
                placeholderSurfaceA00 = PlaceholderSurface.A00(c116975eZ.A06);
                this.A0E = placeholderSurfaceA00;
            }
            this.A0B = placeholderSurfaceA00;
        }
        if (!c6k7.A0H || (codecCapabilities = c116975eZ.A00) == null) {
            z = false;
        } else {
            z = true;
            if (!codecCapabilities.isFeatureSupported("low-latency")) {
            }
        }
        if (c116975eZ.A03.equals("c2.android.av1-dav1d.decoder") && c6k7.A0B) {
            z6 = true;
        }
        if (i10 >= 30 && z && !z6) {
            mediaFormat.setFeatureEnabled("low-latency", true);
            mediaFormat.setInteger("low-latency", 1);
        }
        return new C6PI(mediaCrypto, mediaFormat, this.A0B, c132756Mc, c116975eZ);
    }

    @Override // p000X.AbstractC50901Ogf
    public C51436OtJ A0o(C116975eZ c116975eZ, Throwable th) {
        return new C51446OtT(this.A0B, c116975eZ, th);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0079  */
    @Override // p000X.AbstractC50901Ogf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList A0p(C132756Mc c132756Mc, C6KA c6ka, boolean z) {
        InterfaceC162847jU interfaceC162847jU;
        ArrayList arrayListA03 = C116805eG.A03(c132756Mc, A03(this.A0n, c132756Mc, c6ka, z, this.A0m));
        if (AbstractC116625dy.A02(EnumC116615dx.A0r)) {
            String str = c132756Mc.A0b;
            List listEmptyList = str == null ? Collections.emptyList() : Collections.unmodifiableList(c6ka.Ais(str, z, false));
            if (listEmptyList.size() == arrayListA03.size()) {
                for (int i = 0; i < listEmptyList.size(); i++) {
                    if (!((C116975eZ) listEmptyList.get(i)).A03.equals(((C116975eZ) arrayListA03.get(i)).A03)) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("MCR1 supported decoders differs from MCR2 supported decoders for ");
                        sbA0k.append(c132756Mc);
                        sbA0k.append("\nMCR1 Decoders:\n");
                        A0C(sbA0k, listEmptyList);
                        sbA0k.append("MCR2 Decoders:\n");
                        A0C(sbA0k, arrayListA03);
                        String string = sbA0k.toString();
                        AbstractC116545dq.A04("MediaCodecVideoRenderer2", string);
                        interfaceC162847jU = this.A0e;
                        if (interfaceC162847jU != null) {
                            interfaceC162847jU.logWarning(string);
                        }
                    }
                }
            } else {
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("MCR1 supported decoders differs from MCR2 supported decoders for ");
                sbA0k2.append(c132756Mc);
                sbA0k2.append("\nMCR1 Decoders:\n");
                A0C(sbA0k2, listEmptyList);
                sbA0k2.append("MCR2 Decoders:\n");
                A0C(sbA0k2, arrayListA03);
                String string2 = sbA0k2.toString();
                AbstractC116545dq.A04("MediaCodecVideoRenderer2", string2);
                interfaceC162847jU = this.A0e;
                if (interfaceC162847jU != null) {
                }
            }
        }
        return arrayListA03;
    }

    @Override // p000X.AbstractC50901Ogf
    public void A0s() {
        super.A0s();
        this.A00 = 0;
    }

    @Override // p000X.AbstractC50901Ogf
    public void A0u() {
        C6KT c6kt = this.A0p;
        Handler handler = c6kt.A00;
        if (handler != null) {
            handler.post(new RunnableC51169OlQ(c6kt));
        }
    }

    @Override // p000X.AbstractC50901Ogf
    public void A0v() {
        if (!this.A0h) {
            A04();
        }
        if (this.A0l) {
            A06();
        }
    }

    @Override // p000X.AbstractC50901Ogf
    public void A0w(long j) {
        super.A0w(j);
        if (this.A0m) {
            return;
        }
        this.A00--;
    }

    @Override // p000X.AbstractC50901Ogf
    public void A0y(MediaFormat mediaFormat, C132756Mc c132756Mc) {
        int integer;
        int integer2;
        InterfaceC56015RuL interfaceC56015RuL = super.A0I;
        if (interfaceC56015RuL != null) {
            interfaceC56015RuL.D6W(this.A0W);
        }
        if (this.A0m) {
            integer = c132756Mc.A0Q;
            integer2 = c132756Mc.A0D;
        } else {
            if (mediaFormat == null) {
                AbstractC116205dI.A01(mediaFormat);
                throw C0RU.createAndThrow();
            }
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
        this.A0c = new C6KV(integer, integer2, f);
        this.A0o.A06(c132756Mc.A01);
    }

    @Override // p000X.AbstractC50901Ogf
    public void A0z(C132756Mc c132756Mc) {
        int iA00;
        if (!(super.A0c && A17(c132756Mc)) && ((iA00 = AbstractC116625dy.A00(EnumC116635dz.A07)) <= 0 || c132756Mc.A0Q <= iA00)) {
            return;
        }
        this.A0u.A02 = false;
    }

    @Override // p000X.AbstractC50901Ogf
    public void A10(C132756Mc c132756Mc) {
        if (this.A0x) {
            this.A0u.A00(c132756Mc);
        }
    }

    @Override // p000X.AbstractC50901Ogf
    public void A11(C132756Mc c132756Mc) {
        this.A0u.A00(c132756Mc);
    }

    @Override // p000X.AbstractC50901Ogf
    public void A12(C6KI c6ki) {
        if (this.A0f) {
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
                        bundleA0G.putByteArray("hdr10-plus-info", bArr);
                        interfaceC56015RuL.D2W(bundleA0G);
                    }
                }
            }
        }
    }

    @Override // p000X.AbstractC50901Ogf
    public void A13(C6KI c6ki) {
        if (this.A0m) {
            return;
        }
        this.A00++;
    }

    @Override // p000X.AbstractC50901Ogf
    public void A14(Exception exc) {
        AbstractC116545dq.A05("MediaCodecVideoRenderer2", "Video codec error", exc);
        C6KT c6kt = this.A0p;
        Handler handler = c6kt.A00;
        if (handler != null) {
            handler.post(new RPi(c6kt, exc));
        }
    }

    @Override // p000X.AbstractC50901Ogf
    public void A15(String str, long j) {
        if (this.A0T) {
            A06();
            this.A0T = false;
        }
        C6KT c6kt = this.A0p;
        Handler handler = c6kt.A00;
        if (handler != null) {
            handler.post(new RunnableC51104OkA(c6kt, str, j));
        }
        this.A0H = A0G(str);
        C116975eZ c116975eZ = super.A0J;
        if (c116975eZ == null) {
            AbstractC116205dI.A01(c116975eZ);
            throw C0RU.createAndThrow();
        }
        this.A0f = c116975eZ.A06();
        if (this.A0m) {
            InterfaceC56015RuL interfaceC56015RuL = super.A0I;
            AbstractC116205dI.A01(interfaceC56015RuL);
            this.A0D = new C54139Qq2(interfaceC56015RuL, this);
        }
        if (this.A0x) {
            Util.A0N(this.A0u.A05.A0n);
        }
    }

    @Override // p000X.AbstractC50901Ogf
    public boolean A16() {
        return this.A0g && SystemClock.elapsedRealtime() - this.A09 < 500;
    }

    @Override // p000X.AbstractC50901Ogf
    public boolean A19(C132756Mc c132756Mc, InterfaceC56015RuL interfaceC56015RuL, ByteBuffer byteBuffer, int i, int i2, int i3, long j, long j2, long j3, boolean z, boolean z2) {
        C6P2 c6p2;
        int i4;
        float f;
        int iA0X;
        InterfaceC165207nX interfaceC165207nX;
        AbstractC116205dI.A01(interfaceC56015RuL);
        InterfaceC56015RuL interfaceC56015RuL2 = super.A0I;
        if ((interfaceC56015RuL2 instanceof InterfaceC165207nX) && (interfaceC165207nX = (InterfaceC165207nX) interfaceC56015RuL2) != null && !this.A0I && interfaceC165207nX.BKS() > 30) {
            if (((AbstractC50901Ogf) this).A0C != null) {
                Pair pairB58 = interfaceC165207nX.B58();
                if (AnonymousClass001.A07(pairB58.first) > 0) {
                    ((AbstractC50901Ogf) this).A0E.A00(pairB58);
                }
            }
            this.A0I = true;
        }
        if (this.A06 == -9223372036854775807L) {
            this.A06 = j;
        }
        if (j3 != this.A0a) {
            this.A0o.A07(j3);
            this.A0a = j3;
        }
        long j4 = super.A0L.A01;
        long j5 = j3 - j4;
        if (!z || z2) {
            int i5 = ((AbstractC50896Oga) this).A01;
            boolean z3 = i5 == 2;
            long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            long j6 = j3 - j;
            long j7 = (long) (j6 / ((AbstractC50901Ogf) this).A00);
            if (z3) {
                j7 -= jElapsedRealtime - j2;
            }
            if (this.A0B == this.A0E) {
                if (j7 < -30000) {
                    A0A(interfaceC56015RuL, i);
                    A08(j7);
                }
                return false;
            }
            boolean z4 = i5 == 2;
            boolean z5 = this.A0R ? !this.A0S : z4 || this.A0Q;
            long jElapsedRealtime2 = (SystemClock.elapsedRealtime() * 1000) - this.A08;
            try {
            } catch (IllegalStateException e) {
                if (!A0D()) {
                    throw e;
                }
            }
            if (this.A07 != -9223372036854775807L || j < j4 || (!z5 && (!z4 || j7 >= -30000 || jElapsedRealtime2 <= 100000))) {
                if (z3 && j != this.A06) {
                    long jNanoTime = System.nanoTime();
                    long jA03 = this.A0o.A03(jNanoTime + (j7 * 1000));
                    long j8 = (jA03 - jNanoTime) / 1000;
                    boolean z6 = this.A07 != -9223372036854775807L;
                    if (j8 < -500000 && !z2 && (iA0X = A0X(j)) != 0) {
                        C6P2 c6p22 = ((AbstractC50901Ogf) this).A0E;
                        if (z6) {
                            c6p22.A0A += iA0X;
                            c6p22.A0B += this.A00;
                        } else {
                            c6p22.A06++;
                            A07(iA0X, this.A00);
                        }
                        if (AbstractC50901Ogf.A0W(this)) {
                            A0t();
                        }
                    } else {
                        if (j8 < -30000 && !z2) {
                            if (z6) {
                                A0A(interfaceC56015RuL, i);
                            } else {
                                AbstractC115865ce.A01("dropVideoBuffer");
                                interfaceC56015RuL.Cmy(i);
                                AbstractC115865ce.A00();
                                A07(0, 1);
                            }
                            A08(j8);
                            return true;
                        }
                        if (j8 < 50000) {
                            if (jA03 == this.A0b) {
                                A0A(interfaceC56015RuL, i);
                            } else {
                                InterfaceC161827hk interfaceC161827hk = this.A0F;
                                if (interfaceC161827hk != null) {
                                    interfaceC161827hk.Cda(((AbstractC50901Ogf) this).A0A, c132756Mc, j5, jA03);
                                }
                                A0B(interfaceC56015RuL, i, jA03);
                                this.A0Z = -9223372036854775807L;
                            }
                            A08(j8);
                            this.A0b = jA03;
                            return true;
                        }
                        float f2 = c132756Mc.A01;
                        float f3 = f2 != -1.0f ? f2 : 30.0f;
                        UUID uuid = AbstractC51151Ol2.A04;
                        int iA0C = (int) Util.A0C(j);
                        int iA0C2 = (int) Util.A0C(j6);
                        if (iA0C2 > 1000 && iA0C2 < 10000) {
                            int i6 = iA0C + iA0C2;
                            int i7 = this.A02;
                            int i8 = i7 + this.A03;
                            if (i6 > i8 + SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) {
                                if (iA0C <= i7 || iA0C >= i8) {
                                    if (iA0C > i8) {
                                        c6p2 = ((AbstractC50901Ogf) this).A0E;
                                        i4 = c6p2.A0E;
                                        f = iA0C2;
                                    }
                                    this.A02 = iA0C;
                                    this.A03 = iA0C2;
                                    return false;
                                }
                                c6p2 = ((AbstractC50901Ogf) this).A0E;
                                i4 = c6p2.A0E;
                                f = i6 - i8;
                                c6p2.A0E = i4 + ((int) ((f * f3) / 1000.0d));
                                this.A02 = iA0C;
                                this.A03 = iA0C2;
                                return false;
                            }
                        }
                    }
                }
                return false;
            }
            long jNanoTime2 = System.nanoTime();
            InterfaceC161827hk interfaceC161827hk2 = this.A0F;
            if (interfaceC161827hk2 != null) {
                interfaceC161827hk2.Cda(((AbstractC50901Ogf) this).A0A, c132756Mc, j5, jNanoTime2);
            }
            A0B(interfaceC56015RuL, i, jNanoTime2);
            A08(j7);
        } else {
            A0A(interfaceC56015RuL, i);
        }
        this.A0Z = -9223372036854775807L;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0015  */
    @Override // p000X.AbstractC50901Ogf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A1A(C116975eZ c116975eZ) {
        boolean z;
        Surface surface = this.A0B;
        if (surface == null || (!this.A0G && !surface.isValid())) {
            z = A0F(c116975eZ);
        }
        if (AbstractC116625dy.A02(EnumC116615dx.A1p) && z && A0H(false)) {
            A06();
        }
        return z;
    }

    public void A1B(long j) {
        A0x(j);
        C6KV c6kv = this.A0c;
        if (!c6kv.equals(C6KV.A03) && !c6kv.equals(this.A0C)) {
            this.A0C = c6kv;
            this.A0p.A02(c6kv);
        }
        ((AbstractC50901Ogf) this).A0E.A09++;
        this.A0R = true;
        if (!this.A0S) {
            this.A0S = true;
            this.A0p.A04(this.A0B);
            this.A0M = true;
        }
        A0w(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:204:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0140  */
    @Override // p000X.AbstractC50896Oga, p000X.InterfaceC55597RlK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BQT(int i, Object obj) throws Throwable {
        Surface surface;
        Surface surface2;
        Surface surface3;
        boolean z;
        Surface surface4;
        if (i != 1) {
            if (i == 7) {
                this.A0F = (InterfaceC161827hk) obj;
                return;
            }
            if (i == 10) {
                int iA01 = AnonymousClass001.A01(obj);
                if (this.A0X != iA01) {
                    this.A0X = iA01;
                    if (this.A0m) {
                        A0q();
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 4) {
                int iIntValue = ((Number) obj).intValue();
                this.A0W = iIntValue;
                InterfaceC56015RuL interfaceC56015RuL = super.A0I;
                if (interfaceC56015RuL != null) {
                    interfaceC56015RuL.D6W(iIntValue);
                    return;
                }
                return;
            }
            if (i == 5) {
                C6KO c6ko = this.A0o;
                int iIntValue2 = ((Number) obj).intValue();
                if (c6ko.A01 != iIntValue2) {
                    c6ko.A01 = iIntValue2;
                    C6KO.A02(c6ko, true);
                    return;
                }
                return;
            }
            if (i == 13) {
                AbstractC116205dI.A01(obj);
                Collection collection = (Collection) obj;
                C6KU c6ku = this.A0u;
                CopyOnWriteArrayList copyOnWriteArrayList = c6ku.A01;
                if (copyOnWriteArrayList == null) {
                    c6ku.A01 = new CopyOnWriteArrayList(collection);
                    return;
                } else {
                    copyOnWriteArrayList.clear();
                    c6ku.A01.addAll(collection);
                    return;
                }
            }
            if (i == 14) {
                AbstractC116205dI.A01(obj);
                C6MU c6mu = (C6MU) obj;
                if (c6mu.A01 == 0 || c6mu.A00 == 0 || (surface4 = this.A0B) == null) {
                    return;
                }
                C6KU c6ku2 = this.A0u;
                Pair pair = c6ku2.A00;
                if (pair != null && pair.first.equals(surface4) && c6ku2.A00.second.equals(c6mu)) {
                    return;
                }
                c6ku2.A00 = Pair.create(surface4, c6mu);
                return;
            }
            return;
        }
        if (obj instanceof Surface) {
            Surface surface5 = (Surface) obj;
            surface = surface5;
            surface2 = surface5;
            if (surface5 == null) {
            }
            boolean zA02 = AbstractC116625dy.A02(EnumC116615dx.A0W);
            surface3 = this.A0B;
            if (surface3 != surface2) {
                if (surface2 == null || surface2 == this.A0E) {
                    return;
                }
                C6KV c6kv = this.A0C;
                if (c6kv != null) {
                    this.A0p.A02(c6kv);
                }
                if (this.A0M) {
                    this.A0p.A04(this.A0B);
                    return;
                }
                return;
            }
            if (surface2 != null && surface3 == null && this.A0K) {
                z = true;
                if (!A0H(false)) {
                }
            } else {
                z = false;
            }
            this.A0B = surface2;
            this.A09 = SystemClock.elapsedRealtime();
            C6KO c6ko2 = this.A0o;
            Surface surface6 = surface2;
            if (surface2 instanceof PlaceholderSurface) {
                surface6 = null;
            }
            if (c6ko2.A07 != surface6) {
                C6KO.A01(c6ko2);
                c6ko2.A07 = surface6;
                C6KO.A02(c6ko2, true);
            }
            this.A0M = false;
            int i2 = ((AbstractC50896Oga) this).A01;
            if (this.A0O && A0H(this.A0U)) {
                z = true;
            }
            InterfaceC56015RuL interfaceC56015RuL2 = super.A0I;
            if (this.A0J && interfaceC56015RuL2 == null && A0H(false)) {
                this.A0T = true;
            }
            if (interfaceC56015RuL2 == null) {
                if (this.A0L && (i2 == 1 || i2 == 2)) {
                }
                if (surface2 != null) {
                    if (surface2 != this.A0E) {
                    }
                }
                this.A0C = null;
                A04();
                return;
            }
            if (surface2 != null && !this.A0H) {
                if (zA02) {
                    try {
                        interfaceC56015RuL2.D2P(surface2);
                    } catch (IllegalStateException unused) {
                        A0q();
                        A0t();
                    }
                } else {
                    interfaceC56015RuL2.D2P(surface2);
                }
                if (surface2 != this.A0E) {
                    C6KV c6kv2 = this.A0C;
                    if (c6kv2 != null) {
                        this.A0p.A02(c6kv2);
                    }
                    A04();
                    if (i2 == 2 || z) {
                        if (this.A0N && z && super.A0I == null) {
                            A0t();
                        }
                        A06();
                        return;
                    }
                    return;
                }
                this.A0C = null;
                A04();
                return;
            }
            A0q();
            A0t();
            if (surface2 != null) {
            }
            this.A0C = null;
            A04();
            return;
        }
        surface = null;
        PlaceholderSurface placeholderSurface = this.A0E;
        if (placeholderSurface != null) {
            surface2 = placeholderSurface;
        } else {
            C116975eZ c116975eZ = super.A0J;
            surface2 = surface;
            if (c116975eZ != null) {
                surface2 = surface;
                if (A0F(c116975eZ)) {
                    PlaceholderSurface placeholderSurfaceA00 = PlaceholderSurface.A00(c116975eZ.A06);
                    this.A0E = placeholderSurfaceA00;
                    surface2 = placeholderSurfaceA00;
                }
            }
        }
        boolean zA022 = AbstractC116625dy.A02(EnumC116615dx.A0W);
        surface3 = this.A0B;
        if (surface3 != surface2) {
        }
    }

    @Override // p000X.InterfaceC56110RwA
    public boolean BX2() {
        return super.A0Z;
    }

    @Override // p000X.AbstractC50901Ogf, p000X.InterfaceC56110RwA
    public boolean BaO() {
        return A0H(false);
    }

    @Override // p000X.AbstractC50901Ogf, p000X.InterfaceC56110RwA
    public void Cpp(long j, long j2) {
        super.Cpp(j, j2);
    }

    @Override // p000X.AbstractC50901Ogf, p000X.AbstractC50896Oga, p000X.InterfaceC56110RwA
    public void D30(float f, float f2) {
        super.D30(f, f2);
        C6KO c6ko = this.A0o;
        c6ko.A00 = f;
        c6ko.A02 = 0L;
        c6ko.A03 = -1L;
        c6ko.A04 = -1L;
        C6KO.A02(c6ko, false);
    }

    @Override // p000X.InterfaceC56110RwA, p000X.InterfaceC55898Rs0
    public String getName() {
        return "MediaCodecVideoRenderer2";
    }
}
