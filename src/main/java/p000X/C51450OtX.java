package p000X;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.media3.common.util.Util;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* renamed from: X.OtX, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51450OtX extends AbstractC51019Oid {
    public static final C51450OtX $redex_init_class = null;
    public int A00;
    public int A01;
    public long A02;
    public long A03;

    @Deprecated
    public long A04;
    public long A05;
    public long A06;
    public Uri A07;
    public Handler A08;
    public C132516Le A09;
    public InterfaceC56106Rw6 A0A;
    public C6N1 A0B;
    public C133166Nr A0C;
    public C115825ca A0D;
    public C52539Pp8 A0E;
    public C6NL A0F;
    public IOException A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0K;
    public Uri A0N;
    public InterfaceC55897Rrz A0O;
    public final C6LV A0P;
    public final C6N1 A0Q;
    public final InterfaceC55610RlX A0R;
    public final C52748Psj A0S;
    public final C7ZD A0T;
    public final RUN A0U;
    public final Object A0V;
    public final Runnable A0W;
    public final Runnable A0X;
    public final SparseArray A0Y;
    public final InterfaceC55596RlJ A0Z;
    public final C6N3 A0a;
    public final InterfaceC55603RlQ A0b;
    public final InterfaceC55611RlY A0c;
    public final InterfaceC55612RlZ A0d;
    public final InterfaceC55707Rn8 A0e;
    public final C52538Pp7 A0f;
    public final C53892Qi8 A0g;
    public final InterfaceC55559RkS A0h;
    public final QGU A0i;
    public final InterfaceC55560RkT A0j;
    public final boolean A0k;
    public final boolean A0l;
    public boolean A0J = false;
    public long A0L = 0;
    public long A0M = 0;

    static {
        C115885cg.A00("goog.exo.dash");
    }

    public C51450OtX(C6LV c6lv, InterfaceC55596RlJ interfaceC55596RlJ, C6N3 c6n3, InterfaceC55603RlQ interfaceC55603RlQ, InterfaceC55610RlX interfaceC55610RlX, InterfaceC55612RlZ interfaceC55612RlZ, C52748Psj c52748Psj, C115825ca c115825ca, InterfaceC55707Rn8 interfaceC55707Rn8, C7ZD c7zd, C52538Pp7 c52538Pp7, InterfaceC55559RkS interfaceC55559RkS, C6NL c6nl, long j, boolean z) {
        boolean z2 = false;
        this.A0P = c6lv;
        this.A09 = c6lv.A02;
        C132496Lc c132496Lc = c6lv.A03;
        AbstractC116205dI.A01(c132496Lc);
        Uri uri = c132496Lc.A01;
        this.A07 = uri;
        this.A0N = uri;
        this.A0F = c6nl;
        this.A0Z = interfaceC55596RlJ;
        this.A0d = interfaceC55612RlZ;
        this.A0h = interfaceC55559RkS;
        this.A0a = c6n3;
        this.A0R = interfaceC55610RlX;
        this.A04 = j;
        this.A0b = interfaceC55603RlQ;
        this.A0T = c7zd;
        this.A0S = c52748Psj;
        this.A0k = z;
        this.A0e = interfaceC55707Rn8;
        this.A0f = c52538Pp7;
        this.A0g = new C53892Qi8();
        if (c6nl != null && !c6nl.A0Q) {
            z2 = true;
        }
        this.A0l = z2;
        this.A0Q = new C6N1(null, super.A04.A02, 0, 0L);
        this.A0V = AnonymousClass001.A0S();
        this.A0Y = AbstractC36435HSq.A0f();
        this.A0D = c115825ca;
        this.A0j = new RDR(this);
        this.A03 = -9223372036854775807L;
        this.A02 = -9223372036854775807L;
        if (z2) {
            AbstractC116205dI.A06(!c6nl.A0Q);
            this.A0c = new R0G();
            return;
        }
        this.A0i = new QGU(this);
        this.A0c = new R0H(this);
        this.A0U = new RUN(this);
        this.A0X = new RSL(c7zd, this);
        this.A0W = new RunnableC54815ROh(this);
    }

    public static LinkedList A00(C6NL c6nl) {
        QOF qofA00;
        List list;
        LinkedList linkedListA11 = null;
        if (c6nl != null && c6nl.A0P.size() >= 1 && (qofA00 = C6NL.A00(c6nl, 0)) != null && (list = qofA00.A03) != null) {
            linkedListA11 = C18N.A11();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                QXX qxxA0Z = AbstractC50863Ofy.A0Z(it);
                if (qxxA0Z.A05 == 3) {
                    linkedListA11.add(qxxA0Z);
                }
            }
        }
        return linkedListA11;
    }

    public static Set A01(List list) {
        List list2;
        if (list == null || list.isEmpty() || (list2 = ((QXX) C18N.A0p(list)).A0D) == null) {
            return Collections.emptySet();
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String str = AbstractC50863Ofy.A0b(it).A03.A0a;
            if (str != null) {
                hashSetA0x.add(str);
            }
        }
        return hashSetA0x;
    }

    public static void A02(InterfaceC164417m8 interfaceC164417m8, R0F r0f, C51450OtX c51450OtX, int i) {
        c51450OtX.A0C.A01(interfaceC164417m8, r0f, i);
        c51450OtX.A0Q.A02(null, new C6O1(r0f.A01), null, r0f.A00, -1, 0, 0, -9223372036854775807L, -9223372036854775807L);
    }

    public static void A03(C51450OtX c51450OtX) {
        long j = c51450OtX.A0F.A09;
        if (j == 0) {
            j = LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
        }
        long jMax = Math.max(0L, (c51450OtX.A06 + j) - SystemClock.elapsedRealtime());
        RUN run = c51450OtX.A0U;
        run.A00 = "scheduled_refresh";
        c51450OtX.A08.postDelayed(run, jMax);
    }

    public static void A04(C51450OtX c51450OtX, long j) throws C52138Pcm {
        c51450OtX.A02 = j;
        if (c51450OtX.A0T.A10) {
            A08(c51450OtX, true);
        } else {
            A07(c51450OtX, true);
        }
    }

    public static void A05(C51450OtX c51450OtX, IOException iOException) throws C52138Pcm {
        Log.e("DashMediaSource", "Failed to resolve time offset.", iOException);
        if (c51450OtX.A0T.A10) {
            A08(c51450OtX, true);
        } else {
            A07(c51450OtX, true);
        }
    }

    public static void A06(C51450OtX c51450OtX, String str) {
        Uri uri;
        int i;
        c51450OtX.A08.removeCallbacks(c51450OtX.A0U);
        boolean zA1S = AnonymousClass001.A1S(c51450OtX.A0C.A00);
        HashMap mapA0w = AnonymousClass001.A0w();
        AbstractC93734aB.A1U("already_loading", mapA0w, zA1S);
        mapA0w.put("reason", str);
        boolean zA1O = AnonymousClass001.A1O(str.compareTo("scheduled_refresh"));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = c51450OtX.A0L;
        long j2 = j == 0 ? 0L : jElapsedRealtime - j;
        long j3 = c51450OtX.A0M;
        long j4 = j3 != 0 ? jElapsedRealtime - j3 : 0L;
        if (zA1O) {
            c51450OtX.A0L = jElapsedRealtime;
        } else {
            c51450OtX.A0M = jElapsedRealtime;
        }
        AbstractC93734aB.A1T("since_last_scheduled_ms", mapA0w, j2);
        AbstractC93734aB.A1T("since_last_unscheduled_ms", mapA0w, j4);
        c51450OtX.A0e.BfW("manifest_refresh", "DashMediaSource", mapA0w);
        C133166Nr c133166Nr = c51450OtX.A0C;
        if (c133166Nr.A01 == null) {
            if (c133166Nr.A00 != null) {
                c51450OtX.A0I = true;
                return;
            }
            synchronized (c51450OtX.A0V) {
                uri = c51450OtX.A07;
            }
            c51450OtX.A0I = false;
            Map mapEmptyMap = Collections.emptyMap();
            C6OE c6oe = new C6OE();
            C6OF c6of = C6OF.A02;
            C7ZD c7zd = c51450OtX.A0T;
            String str2 = c7zd.A0T ? "fb4a-live-video" : "";
            String str3 = c51450OtX.A0f.A00;
            C6OD c6od = new C6OD(c6of, c6oe, "", null, null, null, str2, str3, null, null, -1, -1, -1, -1, 0, -1, -1, -1, -1, -1L, -1L, -1L, -1L, -1L, -1L, -1L, false, false, false, false, false, false);
            AbstractC116205dI.A04(uri, "The uri must be set.");
            C6OB c6ob = new C6OB(uri, c6od, null, mapEmptyMap, null, 1, 1, 0L, 0L, -1L);
            if (c7zd.A0h && !TextUtils.isEmpty(str3)) {
                AbstractC139646gE.A01(c6ob, "x-fb-psid", str3);
            }
            R0F r0f = new R0F(c51450OtX.A0A, c6ob, c51450OtX.A0d, 4);
            R0B r0b = new R0B(c51450OtX.A0i.A00);
            int i2 = ((C132986Mz) c51450OtX.A0R).A00;
            if (i2 == -1) {
                i2 = 3;
            }
            if (c7zd.A0a && (i = c7zd.A08) >= 0 && !c51450OtX.A0K) {
                i2 = i;
            }
            A02(r0b, r0f, c51450OtX, i2);
        }
    }

    @Deprecated
    public static void A07(C51450OtX c51450OtX, boolean z) throws C52138Pcm {
        boolean z2;
        int i = 0;
        while (true) {
            SparseArray sparseArray = c51450OtX.A0Y;
            if (i >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i);
            int i2 = c51450OtX.A00;
            if (iKeyAt >= i2) {
                ((C54287Qzh) sparseArray.valueAt(i)).A01(c51450OtX.A0F, iKeyAt - i2);
            }
            i++;
        }
        int size = c51450OtX.A0F.A0P.size() - 1;
        QOF qofA00 = C6NL.A00(c51450OtX.A0F, size);
        long jA02 = c51450OtX.A0F.A02(size);
        long jA0A = Util.A0A(c51450OtX.A02);
        UUID uuid = AbstractC51151Ol2.A04;
        long jA0B = Util.A0B(jA0A);
        QOF qofA002 = C6NL.A00(c51450OtX.A0F, 0);
        long jA022 = c51450OtX.A0F.A02(0);
        boolean zA09 = A09(qofA002);
        long jA0B2 = 0;
        int i3 = 0;
        while (true) {
            List list = qofA002.A03;
            if (i3 >= list.size()) {
                break;
            }
            QXX qxxA0a = AbstractC50863Ofy.A0a(list, i3);
            List list2 = qxxA0a.A0D;
            if ((!zA09 || qxxA0a.A05 != 3) && !list2.isEmpty()) {
                InterfaceC56096Rvl interfaceC56096RvlA01 = AbstractC54000QlN.A01(list2);
                if (interfaceC56096RvlA01 == null || interfaceC56096RvlA01.Aag(jA022, jA0B) == 0) {
                    break;
                } else {
                    jA0B2 = Math.max(jA0B2, interfaceC56096RvlA01.BJk(interfaceC56096RvlA01.Aou(jA022, jA0B)));
                }
            }
            i3++;
        }
        jA0B2 = 0;
        boolean zA092 = A09(qofA00);
        long jMin = Long.MAX_VALUE;
        int i4 = 0;
        while (true) {
            List list3 = qofA00.A03;
            if (i4 >= list3.size()) {
                break;
            }
            QXX qxxA0a2 = AbstractC50863Ofy.A0a(list3, i4);
            List list4 = qxxA0a2.A0D;
            if ((!zA092 || qxxA0a2.A05 != 3) && !list4.isEmpty()) {
                InterfaceC56096Rvl interfaceC56096RvlA012 = AbstractC54000QlN.A01(list4);
                if (interfaceC56096RvlA012 == null) {
                    jMin = jA02;
                    break;
                }
                long jAag = interfaceC56096RvlA012.Aag(jA02, jA0B);
                if (jAag == 0) {
                    jMin = 0;
                    break;
                } else {
                    long jA0M = AbstractC50864Ofz.A0M(interfaceC56096RvlA012.Aou(jA02, jA0B), jAag);
                    jMin = Math.min(jMin, interfaceC56096RvlA012.BJk(jA0M) + interfaceC56096RvlA012.Akt(jA0M, jA02));
                }
            }
            i4++;
        }
        long jA0B3 = 0;
        if (c51450OtX.A0F.A0Q) {
            int i5 = 0;
            while (true) {
                List list5 = qofA00.A03;
                if (i5 < list5.size()) {
                    InterfaceC56096Rvl interfaceC56096RvlA013 = AbstractC54000QlN.A01(AbstractC50863Ofy.A0a(list5, i5).A0D);
                    if (interfaceC56096RvlA013 == null || interfaceC56096RvlA013.BXI()) {
                        break;
                    } else {
                        i5++;
                    }
                } else {
                    long j = c51450OtX.A02;
                    long jA0B4 = Util.A0B(j != 0 ? SystemClock.elapsedRealtime() + j : System.currentTimeMillis());
                    C6NL c6nl = c51450OtX.A0F;
                    jMin = Math.min((jA0B4 - Util.A0B(c6nl.A02)) - Util.A0B(C6NL.A00(c6nl, size).A00), jMin);
                    long j2 = c51450OtX.A0F.A0D;
                    if (j2 != -9223372036854775807L) {
                        long jA0B5 = jMin - Util.A0B(j2);
                        while (jA0B5 < 0 && size > 0) {
                            size--;
                            jA0B5 += c51450OtX.A0F.A02(size);
                        }
                        jA0B2 = size == 0 ? Math.max(jA0B2, jA0B5) : c51450OtX.A0F.A02(0);
                    }
                    z2 = true;
                }
            }
            z2 = false;
        } else {
            z2 = false;
        }
        long jA023 = jMin - jA0B2;
        for (int i6 = 0; i6 < AbstractC22353AkE.A05(c51450OtX.A0F.A0P, 1); i6++) {
            jA023 += c51450OtX.A0F.A02(i6);
        }
        C6NL c6nl2 = c51450OtX.A0F;
        if (c6nl2.A0Q) {
            long j3 = c51450OtX.A04;
            if (j3 == -1) {
                j3 = c6nl2.A0C;
                if (j3 == -9223372036854775807L) {
                    j3 = LocationComponentOptions.STALE_STATE_DELAY_MS;
                }
            }
            jA0B3 = jA023 - Util.A0B(j3);
            if (jA0B3 < 5000000) {
                jA0B3 = Math.min(5000000L, jA023 / 2);
            }
        }
        long jA0C = c6nl2.A02 + C6NL.A00(c6nl2, 0).A00 + Util.A0C(jA0B2);
        C7ZD c7zd = c51450OtX.A0T;
        if (c7zd.A0z) {
            jA0B2 = Util.A0B(c51450OtX.A0F.A0A);
        }
        if (c7zd.A0t) {
            jA0B2 -= Util.A0B(c51450OtX.A0F.A0A);
        }
        C6NL c6nl3 = c51450OtX.A0F;
        long j4 = c6nl3.A02;
        long j5 = c51450OtX.A02;
        int i7 = c51450OtX.A00;
        C6LV c6lv = c51450OtX.A0P;
        boolean z3 = c6nl3.A0Q;
        C132516Le c132516Le = z3 ? c51450OtX.A09 : null;
        C6MY c6my = new C6MY();
        AbstractC116205dI.A06(z3 == AnonymousClass001.A1S(c132516Le));
        c6my.A03 = j4;
        c6my.A06 = jA0C;
        c6my.A01 = j5;
        c6my.A00 = i7;
        c6my.A02 = jA0B2;
        c6my.A05 = jA023;
        c6my.A04 = jA0B3;
        c6my.A09 = c6nl3;
        c6my.A08 = c6lv;
        c6my.A07 = c132516Le;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c51450OtX.A0A(c6my);
        if (c51450OtX.A0l) {
            return;
        }
        Handler handler = c51450OtX.A08;
        Runnable runnable = c51450OtX.A0X;
        handler.removeCallbacks(runnable);
        if (z2) {
            c51450OtX.A08.postDelayed(runnable, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
        }
        if (c51450OtX.A0I) {
            A06(c51450OtX, "process_manifest");
            return;
        }
        if (z) {
            C6NL c6nl4 = c51450OtX.A0F;
            if (!c6nl4.A0Q || c6nl4.A09 == -9223372036854775807L) {
                return;
            }
            A03(c51450OtX);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00eb, code lost:
    
        r9 = r19;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x027d A[PHI: r0
      0x027d: PHI (r0v65 long) = (r0v64 long), (r0v76 long) binds: [B:132:0x0273, B:135:0x0279] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x018b A[PHI: r2
      0x018b: PHI (r2v16 long) = (r2v15 long), (r2v32 long) binds: [B:71:0x017f, B:75:0x0189] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01c2 A[PHI: r7
      0x01c2: PHI (r7v9 long) = (r7v8 long), (r7v22 long) binds: [B:86:0x01b6, B:90:0x01c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A08(C51450OtX c51450OtX, boolean z) throws C52138Pcm {
        boolean z2;
        long jMin;
        long jA0C;
        InterfaceC56096Rvl interfaceC56096RvlA01;
        long jMin2;
        long jA0C2;
        long j;
        long j2;
        long jMax;
        float f;
        float f2;
        float f3;
        float f4;
        long j3;
        C7ZD c7zd;
        long jA0B;
        C52657Pr5 c52657Pr5;
        int i = 0;
        while (true) {
            SparseArray sparseArray = c51450OtX.A0Y;
            if (i >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i);
            int i2 = c51450OtX.A00;
            if (iKeyAt >= i2) {
                ((C54287Qzh) sparseArray.valueAt(i)).A01(c51450OtX.A0F, iKeyAt - i2);
            }
            i++;
        }
        QOF qofA00 = C6NL.A00(c51450OtX.A0F, 0);
        int size = c51450OtX.A0F.A0P.size() - 1;
        QOF qofA002 = C6NL.A00(c51450OtX.A0F, size);
        long jA02 = c51450OtX.A0F.A02(size);
        long jA0B2 = Util.A0B(Util.A0A(c51450OtX.A02));
        long jA022 = c51450OtX.A0F.A02(0);
        long jA0B3 = Util.A0B(qofA00.A00);
        boolean zA09 = A09(qofA00);
        long jMax2 = jA0B3;
        int i3 = 0;
        while (true) {
            List list = qofA00.A03;
            if (i3 >= list.size()) {
                jA0B3 = jMax2;
                break;
            }
            QXX qxxA0a = AbstractC50863Ofy.A0a(list, i3);
            List list2 = qxxA0a.A0D;
            boolean z3 = (qxxA0a.A05 == 1 || qxxA0a.A05 == 2) ? false : true;
            if ((!zA09 || !z3) && !list2.isEmpty()) {
                InterfaceC56096Rvl interfaceC56096RvlA012 = AbstractC54000QlN.A01(list2);
                if (interfaceC56096RvlA012 == null || interfaceC56096RvlA012.Aag(jA022, jA0B2) == 0) {
                    break;
                } else {
                    jMax2 = Math.max(jMax2, interfaceC56096RvlA012.BJk(interfaceC56096RvlA012.Aou(jA022, jA0B2)) + jA0B3);
                }
            }
            i3++;
        }
        long jA0B4 = Util.A0B(qofA002.A00);
        boolean zA092 = A09(qofA002);
        long jMin3 = Long.MAX_VALUE;
        int i4 = 0;
        while (true) {
            List list3 = qofA002.A03;
            if (i4 >= list3.size()) {
                break;
            }
            QXX qxxA0a2 = AbstractC50863Ofy.A0a(list3, i4);
            List list4 = qxxA0a2.A0D;
            boolean z4 = (qxxA0a2.A05 == 1 || qxxA0a2.A05 == 2) ? false : true;
            if ((!zA092 || !z4) && !list4.isEmpty()) {
                InterfaceC56096Rvl interfaceC56096RvlA013 = AbstractC54000QlN.A01(list4);
                if (interfaceC56096RvlA013 != null) {
                    long jAag = interfaceC56096RvlA013.Aag(jA02, jA0B2);
                    if (jAag == 0) {
                        break;
                    }
                    long jA0M = AbstractC50864Ofz.A0M(interfaceC56096RvlA013.Aou(jA02, jA0B2), jAag);
                    jMin3 = Math.min(jMin3, interfaceC56096RvlA013.Akt(jA0M, jA02) + interfaceC56096RvlA013.BJk(jA0M) + jA0B4);
                } else {
                    jA0B4 += jA02;
                    break;
                }
            }
            i4++;
        }
        if (c51450OtX.A0F.A0Q) {
            int i5 = 0;
            while (true) {
                List list5 = qofA002.A03;
                if (i5 >= list5.size()) {
                    z2 = true;
                    break;
                }
                InterfaceC56096Rvl interfaceC56096RvlA014 = AbstractC54000QlN.A01(AbstractC50863Ofy.A0a(list5, i5).A0D);
                if (interfaceC56096RvlA014 == null || interfaceC56096RvlA014.BXI()) {
                    break;
                } else {
                    i5++;
                }
            }
        } else {
            z2 = false;
        }
        if (z2) {
            long j4 = c51450OtX.A0F.A0D;
            if (j4 != -9223372036854775807L) {
                jA0B3 = Math.max(jA0B3, jMin3 - Util.A0B(j4));
            }
        }
        long j5 = jMin3 - jA0B3;
        C6NL c6nl = c51450OtX.A0F;
        boolean z5 = c6nl.A0Q;
        if (z5) {
            long j6 = c6nl.A02;
            AbstractC116205dI.A06(j6 != -9223372036854775807L);
            long jA0B5 = (jA0B2 - Util.A0B(j6)) - jA0B3;
            long jA0C3 = Util.A0C(jA0B5);
            C132516Le c132516Le = c51450OtX.A0P.A02;
            long j7 = c132516Le.A02;
            if (j7 != -9223372036854775807L) {
                jMin2 = Math.min(jA0C3, j7);
                jA0C2 = Util.A0C(jA0B5 - j5);
                if (jA0C2 < 0 && jMin2 > 0) {
                    jA0C2 = 0;
                }
                j = c6nl.A08;
                if (j != -9223372036854775807L) {
                    jA0C2 = Math.min(jA0C2 + j, jA0C3);
                }
                j2 = c132516Le.A03;
                if (j2 != -9223372036854775807L) {
                    jA0C2 = Math.max(jA0C2, Math.min(j2, jA0C3));
                    if (jA0C2 > jMin2) {
                        jMin2 = jA0C2;
                    }
                    jMax = c51450OtX.A09.A04;
                    if (jMax == -9223372036854775807L) {
                        C52657Pr5 c52657Pr52 = c6nl.A0F;
                        if (c52657Pr52 != null) {
                            jMax = c52657Pr52.A04;
                            if (jMax == -9223372036854775807L) {
                                jMax = c6nl.A0C;
                                if (jMax == -9223372036854775807L) {
                                    jMax = LocationComponentOptions.STALE_STATE_DELAY_MS;
                                }
                            }
                        }
                    }
                    if (jMax < jA0C2) {
                        jMax = jA0C2;
                    }
                    if (jMax > jMin2) {
                        jMax = Math.max(jA0C2, Math.min(Util.A0C(jA0B5 - Math.min(5000000L, j5 / 2)), jMin2));
                    }
                    f = c132516Le.A01;
                    f2 = f;
                    if (f == -3.4028235E38f) {
                        C52657Pr5 c52657Pr53 = c6nl.A0F;
                        f2 = c52657Pr53 != null ? c52657Pr53.A01 : -3.4028235E38f;
                    }
                    f3 = c132516Le.A00;
                    f4 = f3;
                    if (f3 == -3.4028235E38f) {
                        C52657Pr5 c52657Pr54 = c6nl.A0F;
                        f4 = c52657Pr54 != null ? c52657Pr54.A00 : -3.4028235E38f;
                    }
                    if (f2 == -3.4028235E38f && f4 == -3.4028235E38f && ((c52657Pr5 = c6nl.A0F) == null || c52657Pr5.A04 == -9223372036854775807L)) {
                        f2 = 1.0f;
                        f4 = 1.0f;
                    }
                    C132516Le c132516Le2 = new C132516Le(f4, f2, jMin2, jA0C2, jMax);
                    c51450OtX.A09 = c132516Le2;
                    jA0C = j6 + Util.A0C(jA0B3);
                    j3 = c51450OtX.A04;
                    if (j3 == -1) {
                        j3 = c6nl.A0C;
                        if (j3 == -9223372036854775807L) {
                            j3 = LocationComponentOptions.STALE_STATE_DELAY_MS;
                        }
                    }
                    c7zd = c51450OtX.A0T;
                    if (c7zd.A0u) {
                        jA0B = j5 - Util.A0B(j3);
                        jMin = Math.min(5000000L, j5 / 2);
                        if (jA0B >= jMin) {
                            jMin = jA0B;
                        }
                    } else if (c7zd.A0v) {
                        j3 = c132516Le2.A04;
                        jA0B = j5 - Util.A0B(j3);
                        jMin = Math.min(5000000L, j5 / 2);
                        if (jA0B >= jMin) {
                        }
                    } else {
                        if (!c7zd.A0w) {
                            j3 = c132516Le2.A04;
                        }
                        jA0B = jA0B5 - Util.A0B(j3);
                        jMin = Math.min(5000000L, j5 / 2);
                        if (jA0B >= jMin) {
                        }
                    }
                } else {
                    C52657Pr5 c52657Pr55 = c6nl.A0F;
                    if (c52657Pr55 != null) {
                        j2 = c52657Pr55.A03;
                        if (j2 != -9223372036854775807L) {
                        }
                    }
                    if (jA0C2 > jMin2) {
                    }
                    jMax = c51450OtX.A09.A04;
                    if (jMax == -9223372036854775807L) {
                    }
                    if (jMax < jA0C2) {
                    }
                    if (jMax > jMin2) {
                    }
                    f = c132516Le.A01;
                    f2 = f;
                    if (f == -3.4028235E38f) {
                    }
                    f3 = c132516Le.A00;
                    f4 = f3;
                    if (f3 == -3.4028235E38f) {
                    }
                    if (f2 == -3.4028235E38f) {
                        f2 = 1.0f;
                        f4 = 1.0f;
                    }
                    C132516Le c132516Le22 = new C132516Le(f4, f2, jMin2, jA0C2, jMax);
                    c51450OtX.A09 = c132516Le22;
                    jA0C = j6 + Util.A0C(jA0B3);
                    j3 = c51450OtX.A04;
                    if (j3 == -1) {
                    }
                    c7zd = c51450OtX.A0T;
                    if (c7zd.A0u) {
                    }
                }
            } else {
                C52657Pr5 c52657Pr56 = c6nl.A0F;
                if (c52657Pr56 != null) {
                    j7 = c52657Pr56.A02;
                    if (j7 != -9223372036854775807L) {
                    }
                    jA0C2 = Util.A0C(jA0B5 - j5);
                    if (jA0C2 < 0) {
                        jA0C2 = 0;
                    }
                    j = c6nl.A08;
                    if (j != -9223372036854775807L) {
                    }
                    j2 = c132516Le.A03;
                    if (j2 != -9223372036854775807L) {
                    }
                }
                jMin2 = jA0C3;
                jA0C2 = Util.A0C(jA0B5 - j5);
                if (jA0C2 < 0) {
                }
                j = c6nl.A08;
                if (j != -9223372036854775807L) {
                }
                j2 = c132516Le.A03;
                if (j2 != -9223372036854775807L) {
                }
            }
        } else {
            jMin = 0;
            jA0C = -9223372036854775807L;
        }
        long jA0B6 = jA0B3 - Util.A0B(qofA00.A00);
        long j8 = c6nl.A02;
        long j9 = c51450OtX.A02;
        int i6 = c51450OtX.A00;
        C6LV c6lv = c51450OtX.A0P;
        C132516Le c132516Le3 = z5 ? c51450OtX.A09 : null;
        C6MY c6my = new C6MY();
        AbstractC116205dI.A06(z5 == AnonymousClass001.A1S(c132516Le3));
        c6my.A03 = j8;
        c6my.A06 = jA0C;
        c6my.A01 = j9;
        c6my.A00 = i6;
        c6my.A02 = jA0B6;
        c6my.A05 = j5;
        c6my.A04 = jMin;
        c6my.A09 = c6nl;
        c6my.A08 = c6lv;
        c6my.A07 = c132516Le3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c51450OtX.A0A(c6my);
        if (c51450OtX.A0l) {
            return;
        }
        Handler handler = c51450OtX.A08;
        Runnable runnable = c51450OtX.A0X;
        handler.removeCallbacks(runnable);
        if (z2) {
            Handler handler2 = c51450OtX.A08;
            C6NL c6nl2 = c51450OtX.A0F;
            long jA0A = Util.A0A(c51450OtX.A02);
            int iA05 = AnonymousClass001.A05(c6nl2.A0P);
            QOF qofA003 = C6NL.A00(c6nl2, iA05);
            long jA0B7 = Util.A0B(qofA003.A00);
            long jA023 = c6nl2.A02(iA05);
            long jA0B8 = Util.A0B(jA0A);
            long jA0B9 = Util.A0B(c6nl2.A02);
            long j10 = 5000000;
            int i7 = 0;
            while (true) {
                List list6 = qofA003.A03;
                if (i7 >= list6.size()) {
                    break;
                }
                List list7 = AbstractC50863Ofy.A0a(list6, i7).A0D;
                if (!list7.isEmpty() && (interfaceC56096RvlA01 = AbstractC54000QlN.A01(list7)) != null) {
                    long jB23 = ((jA0B9 + jA0B7) + interfaceC56096RvlA01.B23(jA023, jA0B8)) - jA0B8;
                    if (jB23 < j10 - 100000 || (jB23 > j10 && jB23 < j10 + 100000)) {
                        j10 = jB23;
                    }
                }
                i7++;
            }
            handler2.postDelayed(runnable, C6OZ.A03(RoundingMode.CEILING, j10, 1000L));
        }
        if (c51450OtX.A0I) {
            A06(c51450OtX, "process_manifest");
            return;
        }
        if (z) {
            C6NL c6nl3 = c51450OtX.A0F;
            if (!c6nl3.A0Q || c6nl3.A09 == -9223372036854775807L) {
                return;
            }
            A03(c51450OtX);
        }
    }

    public static boolean A09(QOF qof) {
        int i = 0;
        while (true) {
            List list = qof.A03;
            if (i >= list.size()) {
                return false;
            }
            int i2 = AbstractC50863Ofy.A0a(list, i).A05;
            if (i2 == 1 || i2 == 2) {
                break;
            }
            i++;
        }
        return true;
    }

    @Override // p000X.AbstractC51019Oid
    public void A0B() {
        this.A0I = false;
        this.A0A = null;
        C133166Nr c133166Nr = this.A0C;
        if (c133166Nr != null) {
            c133166Nr.A02(null);
            this.A0C = null;
        }
        this.A06 = 0L;
        this.A05 = 0L;
        this.A0F = this.A0l ? this.A0F : null;
        this.A07 = this.A0N;
        this.A0G = null;
        Handler handler = this.A08;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.A08 = null;
        }
        this.A02 = -9223372036854775807L;
        this.A01 = 0;
        this.A03 = -9223372036854775807L;
        this.A00 = 0;
        this.A0J = false;
        this.A0Y.clear();
        C53892Qi8 c53892Qi8 = this.A0g;
        c53892Qi8.A01.clear();
        c53892Qi8.A00.clear();
        c53892Qi8.A02.clear();
        this.A0a.release();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    @Override // p000X.AbstractC51019Oid
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0C(InterfaceC55897Rrz interfaceC55897Rrz) throws C52138Pcm {
        C7ZD c7zd;
        this.A0O = interfaceC55897Rrz;
        C6N3 c6n3 = this.A0a;
        c6n3.CiR();
        Looper looperMyLooper = Looper.myLooper();
        C6M5 c6m5 = super.A00;
        if (c6m5 == null) {
            AbstractC116205dI.A02(c6m5);
            throw C0RU.createAndThrow();
        }
        c6n3.D32(looperMyLooper, c6m5);
        if (this.A0l) {
            c7zd = this.A0T;
        } else {
            this.A0A = this.A0Z.AJw();
            c7zd = this.A0T;
            int i = c7zd.A00;
            if (i <= 19) {
                boolean z = i >= -19;
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(z ? new RYL(i) : new ThreadFactoryC51037Oiw("Loader:DashMediaSource", 2));
                C24750yX.A0C(executorServiceNewSingleThreadExecutor);
                this.A0C = new C133166Nr(new C133156Nq(new C50939OhL(2), executorServiceNewSingleThreadExecutor));
                this.A08 = Util.A0H(null);
                if ((c7zd.A0E <= 0 || this.A0K) && !c7zd.A0m) {
                    A06(this, "prepare_source_internal");
                }
                if (this.A0F == null) {
                    return;
                }
            }
        }
        if (c7zd.A10) {
            A08(this, false);
        } else {
            A07(this, false);
        }
    }

    public void A0D(R0F r0f) {
        this.A0Q.A03(null, AbstractC50864Ofz.A0Z(r0f.A01, r0f.A02), null, r0f.A00, -1, 0, -9223372036854775807L, -9223372036854775807L);
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x02ae A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02ac  */
    @Override // p000X.InterfaceC56006RuA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC165217nY ALM(C132726Lz c132726Lz, InterfaceC163387kN interfaceC163387kN, long j) {
        C132756Mc[] c132756McArr;
        C132756Mc c132756McA0O;
        Pattern pattern;
        int iMin;
        int iA01 = AnonymousClass001.A01(c132726Lz.A04) - this.A00;
        C6N1 c6n1 = new C6N1(c132726Lz, super.A04.A02, 0, C6NL.A00(this.A0F, iA01).A00);
        C6N2 c6n2 = new C6N2(c132726Lz, super.A03.A02, 0);
        int i = iA01 + this.A00;
        C6NL c6nl = this.A0F;
        C53892Qi8 c53892Qi8 = this.A0g;
        InterfaceC55559RkS interfaceC55559RkS = this.A0h;
        InterfaceC55897Rrz interfaceC55897Rrz = this.A0O;
        C6N3 c6n3 = this.A0a;
        InterfaceC55610RlX interfaceC55610RlX = this.A0R;
        long j2 = this.A02;
        InterfaceC55611RlY interfaceC55611RlY = this.A0c;
        InterfaceC55603RlQ interfaceC55603RlQ = this.A0b;
        InterfaceC55560RkT interfaceC55560RkT = this.A0j;
        C6M5 c6m5 = super.A00;
        if (c6m5 == null) {
            AbstractC116205dI.A02(c6m5);
            throw C0RU.createAndThrow();
        }
        boolean z = this.A0k;
        C7ZD c7zd = this.A0T;
        C52539Pp8 c52539Pp8 = this.A0E;
        C54287Qzh c54287Qzh = new C54287Qzh();
        c54287Qzh.A00 = i;
        c54287Qzh.A0K = c6nl;
        c54287Qzh.A0H = c53892Qi8;
        c54287Qzh.A01 = iA01;
        c54287Qzh.A0I = interfaceC55559RkS;
        c54287Qzh.A03 = interfaceC55897Rrz;
        c54287Qzh.A06 = c6n3;
        c54287Qzh.A05 = c6n2;
        c54287Qzh.A0D = interfaceC55610RlX;
        c54287Qzh.A09 = c6n1;
        c54287Qzh.A02 = j2;
        c54287Qzh.A0E = interfaceC55611RlY;
        c54287Qzh.A0C = interfaceC163387kN;
        c54287Qzh.A07 = interfaceC55603RlQ;
        c54287Qzh.A04 = c6m5;
        c54287Qzh.A0F = c7zd;
        c54287Qzh.A0N = z;
        C54135Qpy c54135Qpy = new C54135Qpy();
        c54135Qpy.A04 = c6nl;
        c54135Qpy.A03 = interfaceC55560RkT;
        c54135Qpy.A01 = interfaceC163387kN;
        c54135Qpy.A05 = new TreeMap();
        c54135Qpy.A00 = Util.A0H(c54135Qpy);
        c54135Qpy.A02 = new C51469Otq();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c54287Qzh.A0J = c54135Qpy;
        c54287Qzh.A0O = new C54301Qzv[0];
        c54287Qzh.A0Q = new C54293Qzn[0];
        c54287Qzh.A0L = new IdentityHashMap();
        c54287Qzh.A0A = AbstractC116625dy.A02(EnumC116615dx.A0X) ? new C54299Qzt(ImmutableList.m410of(), ImmutableList.m410of()) : interfaceC55603RlQ.AJl(c54287Qzh.A0O);
        QOF qofA00 = C6NL.A00(c6nl, iA01);
        List list = qofA00.A04;
        c54287Qzh.A0M = list;
        List list2 = qofA00.A03;
        int size = list2.size();
        SparseIntArray sparseIntArray = new SparseIntArray(size);
        ArrayList arrayListA0u = AnonymousClass001.A0u(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i2 = 0; i2 < size; i2++) {
            sparseIntArray.put(AbstractC50863Ofy.A0a(list2, i2).A04, i2);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            AnonymousClass001.A1J(arrayListA0t, i2);
            arrayListA0u.add(arrayListA0t);
            sparseArray.put(i2, arrayListA0t);
        }
        for (int i3 = 0; i3 < size; i3++) {
            QXX qxxA0a = AbstractC50863Ofy.A0a(list2, i3);
            C52821Pu0 c52821Pu0A00 = C54287Qzh.A00("http://dashif.org/guidelines/trickmode", qxxA0a.A0C);
            if (c52821Pu0A00 == null) {
                c52821Pu0A00 = C54287Qzh.A00("http://dashif.org/guidelines/trickmode", qxxA0a.A0E);
            }
            if (c52821Pu0A00 == null || (iMin = sparseIntArray.get(Integer.parseInt(c52821Pu0A00.A02), -1)) == -1) {
                iMin = i3;
            }
            if (iMin == i3 && qxxA0a.A05 != 1) {
                Iterator it = qxxA0a.A0D.iterator();
                while (true) {
                    if (it.hasNext()) {
                        AbstractC54000QlN abstractC54000QlNA0b = AbstractC50863Ofy.A0b(it);
                        if (abstractC54000QlNA0b != null && abstractC54000QlNA0b.A03.A0J == 16) {
                            break;
                        }
                    } else {
                        C52821Pu0 c52821Pu0A002 = C54287Qzh.A00("urn:mpeg:dash:adaptation-set-switching:2016", qxxA0a.A0E);
                        if (c52821Pu0A002 != null) {
                            String[] strArrSplit = c52821Pu0A002.A02.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, -1);
                            int length = strArrSplit.length;
                            for (int i4 = 0; i4 < length; i4++) {
                                int i5 = sparseIntArray.get(AbstractC93734aB.A01(i4, strArrSplit), -1);
                                if (i5 != -1) {
                                    iMin = Math.min(iMin, i5);
                                }
                            }
                        }
                    }
                }
            }
            if (iMin != i3) {
                Collection collection = (Collection) sparseArray.get(i3);
                List list3 = (List) sparseArray.get(iMin);
                list3.addAll(collection);
                sparseArray.put(i3, list3);
                arrayListA0u.remove(collection);
            }
        }
        int size2 = arrayListA0u.size();
        int[][] iArr = new int[size2][];
        for (int i6 = 0; i6 < size2; i6++) {
            int[] iArrA04 = C1TD.A04((Collection) arrayListA0u.get(i6));
            iArr[i6] = iArrA04;
            Arrays.sort(iArrA04);
        }
        boolean[] zArr = new boolean[size2];
        C132756Mc[][] c132756McArr2 = new C132756Mc[size2][];
        int i7 = 0;
        for (int i8 = 0; i8 < size2; i8++) {
            for (int i9 : iArr[i8]) {
                if (!c54287Qzh.A0N || AbstractC50863Ofy.A0a(list2, i9).A05 != 1) {
                    List list4 = AbstractC50863Ofy.A0a(list2, i9).A0D;
                    for (int i10 = 0; i10 < list4.size(); i10++) {
                        if (((AbstractC54000QlN) list4.get(i10)).A07.isEmpty()) {
                        }
                    }
                }
                zArr[i8] = true;
                i7++;
                break;
            }
            for (int i11 : iArr[i8]) {
                QXX qxxA0a2 = AbstractC50863Ofy.A0a(list2, i11);
                List list5 = AbstractC50863Ofy.A0a(list2, i11).A0B;
                for (int i12 = 0; i12 < list5.size(); i12++) {
                    C52821Pu0 c52821Pu0 = (C52821Pu0) list5.get(i12);
                    if ("urn:scte:dash:cc:cea-608:2015".equals(c52821Pu0.A01)) {
                        C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
                        c133136NoA0M.A02("application/cea-608");
                        c133136NoA0M.A0W = AbstractC10760Rg.A0D(qxxA0a2.A04, ":cea608");
                        c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M);
                        pattern = C54287Qzh.A0R;
                    } else if ("urn:scte:dash:cc:cea-708:2015".equals(c52821Pu0.A01)) {
                        C133136No c133136NoA0M2 = AbstractC50863Ofy.A0M();
                        c133136NoA0M2.A02("application/cea-708");
                        c133136NoA0M2.A0W = AbstractC10760Rg.A0D(qxxA0a2.A04, ":cea708");
                        c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M2);
                        pattern = C54287Qzh.A0S;
                    }
                    String str = c52821Pu0.A02;
                    if (str == null) {
                        c132756McArr = new C132756Mc[]{c132756McA0O};
                        break;
                    }
                    String[] strArrA1b = AbstractC50863Ofy.A1b(str, ";");
                    int length2 = strArrA1b.length;
                    c132756McArr = new C132756Mc[length2];
                    for (int i13 = 0; i13 < length2; i13++) {
                        Matcher matcher = pattern.matcher(strArrA1b[i13]);
                        if (!matcher.matches()) {
                            c132756McArr = new C132756Mc[]{c132756McA0O};
                            break;
                        }
                        int iA0H = AbstractC50864Ofz.A0H(matcher, 1);
                        C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c132756McA0O);
                        c133136NoA0N.A0W = AbstractC10760Rg.A0h(c132756McA0O.A0Y, ":", iA0H);
                        c133136NoA0N.A02 = iA0H;
                        c133136NoA0N.A0Y = matcher.group(2);
                        c132756McArr[i13] = AbstractC50863Ofy.A0O(c133136NoA0N);
                    }
                    c132756McArr2[i8] = c132756McArr;
                    if (c132756McArr.length == 0) {
                        i7++;
                    }
                }
            }
            c132756McArr = new C132756Mc[0];
            c132756McArr2[i8] = c132756McArr;
            if (c132756McArr.length == 0) {
            }
        }
        int size3 = i7 + size2 + list.size();
        C6M3[] c6m3Arr = new C6M3[size3];
        C53493QKa[] c53493QKaArr = new C53493QKa[size3];
        int i14 = 0;
        int i15 = 0;
        while (i14 < size2) {
            int[] iArr2 = iArr[i14];
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            for (int i16 : iArr2) {
                arrayListA0t2.addAll(AbstractC50863Ofy.A0a(list2, i16).A0D);
            }
            int size4 = arrayListA0t2.size();
            C132756Mc[] c132756McArr3 = new C132756Mc[size4];
            for (int i17 = 0; i17 < size4; i17++) {
                C132756Mc c132756Mc = ((AbstractC54000QlN) arrayListA0t2.get(i17)).A03;
                int iAh6 = c6n3.Ah6(c132756Mc);
                C133136No c133136NoA0N2 = AbstractC50863Ofy.A0N(c132756Mc);
                c133136NoA0N2.A05 = iAh6;
                c132756McArr3[i17] = AbstractC50863Ofy.A0O(c133136NoA0N2);
            }
            QXX qxxA0a3 = AbstractC50863Ofy.A0a(list2, iArr2[0]);
            int i18 = qxxA0a3.A04;
            String string = i18 != -1 ? Integer.toString(i18) : AbstractC10760Rg.A0V("unset:", i14);
            int i19 = i15 + 1;
            int i20 = i19 + 1;
            if (!zArr[i14]) {
                i20 = i19;
                i19 = -1;
            }
            int i21 = i20 + 1;
            if (c132756McArr2[i14].length == 0) {
                i21 = i20;
                i20 = -1;
            }
            c6m3Arr[i15] = new C6M3(string, c132756McArr3);
            c53493QKaArr[i15] = new C53493QKa(iArr2, qxxA0a3.A05, 0, i15, i19, i20, -1);
            if (i19 != -1) {
                String strA0Z = AbstractC10760Rg.A0Z(string, ":emsg");
                C133136No c133136NoA0M3 = AbstractC50863Ofy.A0M();
                c133136NoA0M3.A0W = strA0Z;
                c6m3Arr[i19] = new C6M3(strA0Z, AbstractC50863Ofy.A0P(c133136NoA0M3, "application/x-emsg"));
                c53493QKaArr[i19] = new C53493QKa(iArr2, 5, 1, i15, -1, -1, -1);
            }
            if (i20 != -1) {
                c6m3Arr[i20] = new C6M3(AbstractC10760Rg.A0Z(string, ":cc"), c132756McArr2[i14]);
                c53493QKaArr[i20] = new C53493QKa(iArr2, 3, 1, i15, -1, -1, -1);
            }
            i14++;
            i15 = i21;
        }
        int i22 = i15;
        int i23 = 0;
        while (i23 < list.size()) {
            C52611PqI c52611PqI = (C52611PqI) list.get(i23);
            C133136No c133136NoA0M4 = AbstractC50863Ofy.A0M();
            c133136NoA0M4.A0W = AbstractC10760Rg.A0k(c52611PqI.A00, "/", c52611PqI.A01);
            c6m3Arr[i15] = new C6M3(AbstractC10760Rg.A0h(AbstractC10760Rg.A0k(c52611PqI.A00, "/", c52611PqI.A01), ":", i23), AbstractC50863Ofy.A0P(c133136NoA0M4, "application/x-emsg"));
            i15++;
            c53493QKaArr[i22] = new C53493QKa(new int[0], 5, 2, -1, -1, -1, i23);
            i23++;
            i22 = i15;
        }
        Pair pairCreate = Pair.create(new C6M2(c6m3Arr), c53493QKaArr);
        c54287Qzh.A0B = (C6M2) pairCreate.first;
        c54287Qzh.A0P = (C53493QKa[]) pairCreate.second;
        c54287Qzh.A0G = c52539Pp8;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0Y.put(c54287Qzh.A00, c54287Qzh);
        return c54287Qzh;
    }

    @Override // p000X.InterfaceC56006RuA
    public C6LV AyV() {
        return this.A0P;
    }

    @Override // p000X.InterfaceC56006RuA
    public void Bjk() {
        this.A0c.Bji();
    }

    @Override // p000X.InterfaceC56006RuA
    public void Cmz(InterfaceC165217nY interfaceC165217nY) {
        C54287Qzh c54287Qzh = (C54287Qzh) interfaceC165217nY;
        C54135Qpy c54135Qpy = c54287Qzh.A0J;
        c54135Qpy.A08 = true;
        c54135Qpy.A00.removeCallbacksAndMessages(null);
        for (C54301Qzv c54301Qzv : c54287Qzh.A0O) {
            c54301Qzv.A0J = c54287Qzh;
            c54301Qzv.A08.A09();
            for (C133216Nw c133216Nw : c54301Qzv.A0U) {
                c133216Nw.A09();
            }
            c54301Qzv.A0H.A02(c54301Qzv);
        }
        c54287Qzh.A08 = null;
        this.A0Y.remove(c54287Qzh.A00);
    }
}
