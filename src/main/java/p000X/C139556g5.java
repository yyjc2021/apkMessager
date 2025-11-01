package p000X;

import android.net.Uri;
import android.os.SystemClock;
import androidx.media3.common.util.Util;
import com.facebook.http.internal.tigonengine.FlowObserverRequestInfo;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.tigon.TigonErrorException;
import com.facebook.tigon.fbtigon.FBTigonConfig;
import com.facebook.tigon.fbtigon.FBTigonService;
import com.facebook.tigon.iface.TigonRequestBuilder;
import com.facebook.tigon.iface.TigonSamplingPolicy;
import com.facebook.tigon.requestprioritization.FBHttpPriorityContext;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;

/* renamed from: X.6g5 */
/* loaded from: classes4.dex */
public final class C139556g5 implements InterfaceC165157nS {
    public static final AtomicInteger A0M = new AtomicInteger();
    public long A00;
    public long A01;
    public C6OB A03;
    public InterfaceC55897Rrz A04;
    public C61572qm A05;
    public C61562ql A06;
    public C60252oL A07;
    public C58822kk A08;
    public C85823z9 A09;
    public FBTigonConfig A0A;
    public FBTigonService A0B;
    public C141986kb A0C;
    public Executor A0D;
    public boolean A0E;
    public final int A0H;
    public final int A0I;
    public final InterfaceC161377h1 A0J;
    public final String A0K;
    public long A02 = 0;
    public final Map A0G = new HashMap();
    public final AtomicInteger A0L = new AtomicInteger(-1);
    public final int A0F = A0M.incrementAndGet();

    public C139556g5(InterfaceC55897Rrz interfaceC55897Rrz, InterfaceC161377h1 interfaceC161377h1, C61572qm c61572qm, C61562ql c61562ql, C60252oL c60252oL, C58822kk c58822kk, FBTigonConfig fBTigonConfig, FBTigonService fBTigonService, String str, Executor executor, int i, int i2) {
        this.A0K = str;
        this.A04 = interfaceC55897Rrz;
        this.A0J = interfaceC161377h1;
        this.A0H = i;
        this.A0I = i2;
        this.A0B = fBTigonService;
        this.A0D = executor;
        this.A08 = c58822kk;
        this.A06 = c61562ql;
        this.A05 = c61572qm;
        this.A07 = c60252oL;
        this.A0A = fBTigonConfig;
    }

    public static void A00(C141986kb c141986kb) throws IOException {
        if (c141986kb != null) {
            try {
                c141986kb.A06.cancel();
                c141986kb.A05.close();
            } catch (IOException e) {
                AbstractC19000nL.A04("TigonDataSource", "Failed to close TigonAttempt", e);
            }
        }
    }

    @Override // p000X.InterfaceC56106Rw6
    public void A7p(InterfaceC55897Rrz interfaceC55897Rrz) {
        AbstractC116205dI.A01(interfaceC55897Rrz);
        this.A04 = interfaceC55897Rrz;
    }

    @Override // p000X.InterfaceC165177nU
    public synchronized Map BAo() {
        C85823z9 c85823z9 = this.A09;
        if (c85823z9 == null) {
            return null;
        }
        HashMap mapA02 = AbstractC141956kY.A02(c85823z9);
        mapA02.put("up-ttfb", Arrays.asList(String.valueOf(this.A02)));
        return mapA02;
    }

    @Override // p000X.InterfaceC56106Rw6
    public synchronized Uri BME() {
        Uri uri;
        C141986kb c141986kb = this.A0C;
        if (c141986kb == null) {
            return null;
        }
        synchronized (c141986kb) {
            uri = c141986kb.A01;
        }
        return uri;
    }

    /* JADX WARN: Removed duplicated region for block: B:266:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0259 A[Catch: all -> 0x02f0, TryCatch #0 {, blocks: (B:247:0x01cf, B:252:0x01e6, B:254:0x01f0, B:256:0x01fe, B:258:0x0204, B:260:0x020b, B:262:0x0215, B:264:0x021b, B:267:0x0228, B:269:0x022e, B:271:0x0238, B:272:0x0241, B:273:0x0248, B:274:0x0249, B:275:0x0250, B:276:0x0251, B:278:0x0259, B:280:0x025f, B:293:0x028b, B:295:0x029a, B:297:0x02a0, B:310:0x02ef, B:298:0x02b7, B:300:0x02c1, B:303:0x02c8, B:304:0x02ca, B:309:0x02d9, B:281:0x0269, B:282:0x026f, B:284:0x0275, B:285:0x0278, B:287:0x027e), top: B:336:0x01cf }] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x026f A[Catch: all -> 0x02f0, TryCatch #0 {, blocks: (B:247:0x01cf, B:252:0x01e6, B:254:0x01f0, B:256:0x01fe, B:258:0x0204, B:260:0x020b, B:262:0x0215, B:264:0x021b, B:267:0x0228, B:269:0x022e, B:271:0x0238, B:272:0x0241, B:273:0x0248, B:274:0x0249, B:275:0x0250, B:276:0x0251, B:278:0x0259, B:280:0x025f, B:293:0x028b, B:295:0x029a, B:297:0x02a0, B:310:0x02ef, B:298:0x02b7, B:300:0x02c1, B:303:0x02c8, B:304:0x02ca, B:309:0x02d9, B:281:0x0269, B:282:0x026f, B:284:0x0275, B:285:0x0278, B:287:0x027e), top: B:336:0x01cf }] */
    @Override // p000X.InterfaceC165177nU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long Cf9(C6OB c6ob) throws IOException {
        LigerSamplePolicy ligerSamplePolicy;
        int i;
        TigonRequestBuilder.TigonRequestImpl tigonRequestImplA04;
        long j;
        FlowObserverRequestInfo flowObserverRequestInfo;
        ByteBuffer byteBufferWrap;
        Object obj;
        long jMin;
        boolean z;
        long j2;
        String str;
        long jMax;
        Matcher matcher;
        C6OB c6ob2 = c6ob;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (C6OD.A00(c6ob2).A0P.containsKey("os_param")) {
            Uri uriBuild = c6ob2.A06;
            if (uriBuild.getQueryParameter("os_param") == null) {
                String strA0c = AnonymousClass001.A0c("os_param", C6OD.A00(c6ob2).A0P);
                if (strA0c != null && strA0c.length() != 0) {
                    Uri.Builder builderBuildUpon = uriBuild.buildUpon();
                    builderBuildUpon.appendQueryParameter("os_param", strA0c);
                    uriBuild = builderBuildUpon.build();
                    C24750yX.A0C(uriBuild);
                }
                long j3 = c6ob2.A05;
                int i2 = c6ob2.A01;
                Uri uri = uriBuild;
                c6ob2 = new C6OB(uri, c6ob2.A07, c6ob2.A08, c6ob2.A09, c6ob2.A0A, i2, c6ob2.A00, j3, c6ob2.A04, c6ob2.A03);
                C6OD.A00(c6ob2).A0P.remove("os_param");
            }
        }
        Iterator it = C6OD.A00(c6ob2).A0P.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            Object key = entryA13.getKey();
            Object value = entryA13.getValue();
            synchronized (this) {
                this.A0G.put(key, value);
            }
        }
        String str2 = C6OD.A00(c6ob2).A0K;
        if (!str2.isEmpty()) {
            String strA0e = C6OD.A00(c6ob2).A0O;
            if (strA0e == null) {
                strA0e = C18O.A0e();
            }
            StringBuilder sbA0n = AnonymousClass001.A0n(str2);
            sbA0n.append(":");
            sbA0n.append(this.A0F);
            String strA0n = C18P.A0n(":", strA0e, sbA0n);
            synchronized (this) {
                this.A0G.put("x-fb-product-log", strA0n);
            }
            C6OD.A00(c6ob2).A0P.put("x-fb-product-log", strA0n);
        }
        synchronized (this) {
            C6OB c6ob3 = this.A03;
            if (c6ob3 != null) {
                throw new OlL(c6ob3, "Datasource already opened", 1);
            }
            this.A03 = c6ob2;
            FBTigonConfig fBTigonConfig = this.A0A;
            TigonSamplingPolicy tigonSamplingPolicy = fBTigonConfig.tigonSamplingPolicy;
            ligerSamplePolicy = new LigerSamplePolicy(tigonSamplingPolicy.mhrSampleWeight, tigonSamplingPolicy.cellTowerInfoWeight, tigonSamplingPolicy.mhrFbcWeight, false);
            String strA0Z = AbstractC10760Rg.A0Z(C6OD.A00(c6ob2).A0H.A03 ? "vps_prefetch_" : "vps_playback_", EnumC132956Mw.A00(C6OD.A00(c6ob2).A08).name);
            int i3 = this.A0L.get();
            String str3 = this.A0K;
            Map map = this.A0G;
            int i4 = this.A0H;
            int i5 = this.A0I;
            if (i3 == -1) {
                i3 = C6OD.A00(c6ob2).A04;
            }
            C61402qR c61402qRA00 = AbstractC141956kY.A00(c6ob2, str3, strA0Z, map, i4, i5, i3);
            C61562ql c61562ql = this.A06;
            i = this.A0F;
            C6OF c6of = C6OD.A00(c6ob2).A0G;
            tigonRequestImplA04 = c61562ql.A04(c61402qRA00, new C61262qA(c6of.A00, c6of.A01), c61402qRA00.A02);
            j = c6ob2.A04;
            int i6 = C6OD.A00(c6ob2).A00;
            FBHttpPriorityContext fBHttpPriorityContext = (FBHttpPriorityContext) tigonRequestImplA04.httpPriorityContext();
            if (fBHttpPriorityContext != null) {
                fBHttpPriorityContext.setVideoPositionAndBufferedDuration(j, i6);
                TigonRequestBuilder tigonRequestBuilder = new TigonRequestBuilder(tigonRequestImplA04);
                tigonRequestBuilder.httpPriorityContext = fBHttpPriorityContext;
                tigonRequestImplA04 = new TigonRequestBuilder.TigonRequestImpl(tigonRequestBuilder);
            }
            byteBufferWrap = null;
            flowObserverRequestInfo = new FlowObserverRequestInfo(this.A07, this.A05.A00(c61402qRA00), fBTigonConfig.tigonSamplingPolicy, null, null);
        }
        byte[] bArr = c6ob2.A0A;
        if (bArr != null) {
            byteBufferWrap = ByteBuffer.wrap(bArr);
        }
        C141986kb c141986kb = new C141986kb(this.A0J, flowObserverRequestInfo, ligerSamplePolicy, this.A0B, tigonRequestImplA04, byteBufferWrap, this.A0D, i);
        synchronized (this) {
            this.A0C = c141986kb;
        }
        try {
            C141996kc c141996kc = c141986kb.A08;
            try {
                synchronized (c141996kc) {
                    while (!c141996kc.A02) {
                        c141996kc.wait();
                    }
                    Exception exc = c141996kc.A00;
                    if (exc != null) {
                        throw exc;
                    }
                    obj = c141996kc.A01;
                }
                C85823z9 c85823z9 = (C85823z9) obj;
                synchronized (this) {
                    this.A09 = c85823z9;
                    int i7 = c85823z9.A00;
                    this.A02 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    long j4 = 0;
                    if (i7 == 200 && j != 0) {
                        j4 = j;
                    }
                    this.A01 = j4;
                    if ((c6ob2.A00 & 1) == 0) {
                        Map map2 = c85823z9.A01;
                        String str4 = (String) map2.get("Content-Length");
                        long j5 = -1;
                        if (str4 == null || str4.isEmpty()) {
                            j2 = -1;
                            str = (String) map2.get("Content-Range");
                            if (str != null && !str.isEmpty()) {
                                matcher = AbstractC141956kY.A00.matcher(str);
                                if (matcher.find()) {
                                    try {
                                        String strGroup = matcher.group(2);
                                        if (strGroup == null) {
                                            AnonymousClass066.A00(strGroup);
                                            throw C0RU.createAndThrow();
                                        }
                                        long j6 = Long.parseLong(strGroup);
                                        String strGroup2 = matcher.group(1);
                                        if (strGroup2 == null) {
                                            AnonymousClass066.A00(strGroup2);
                                            throw C0RU.createAndThrow();
                                        }
                                        j5 = 1 + (j6 - Long.parseLong(strGroup2));
                                    } catch (NullPointerException | NumberFormatException unused) {
                                    }
                                }
                            }
                            jMax = Math.max(j2, j5);
                            if (jMax == -1) {
                                long j7 = c6ob2.A03;
                                if (j7 != -1) {
                                    jMin = Math.min(jMax - this.A01, j7);
                                    this.A00 = jMin;
                                } else {
                                    jMin = jMax - this.A01;
                                    this.A00 = jMin;
                                }
                            } else {
                                jMin = c6ob2.A03;
                                if (jMin != -1) {
                                    this.A00 = jMin;
                                } else {
                                    this.A00 = -1L;
                                    jMin = -1;
                                }
                                z = true;
                            }
                        } else {
                            try {
                                j2 = Long.parseLong(str4);
                            } catch (NumberFormatException unused2) {
                            }
                            str = (String) map2.get("Content-Range");
                            if (str != null) {
                                matcher = AbstractC141956kY.A00.matcher(str);
                                if (matcher.find()) {
                                }
                            }
                            jMax = Math.max(j2, j5);
                            if (jMax == -1) {
                            }
                        }
                        if (i7 >= 200 || i7 > 299) {
                            HashMap mapA02 = AbstractC141956kY.A02(c85823z9);
                            A00(c141986kb);
                            throw new C127345zI(c6ob2, null, null, mapA02, Util.A07, i7);
                        }
                        if (i7 == 200) {
                            HashMap mapA022 = AbstractC141956kY.A02(c85823z9);
                            List list = (List) mapA022.get("x-fb-video-replica");
                            if (list != null && !list.isEmpty()) {
                                A00(c141986kb);
                                throw new C127345zI(c6ob2, new C155127Mi(), "FailoverStreamDryException", mapA022, Util.A07, 200);
                            }
                            List list2 = (List) mapA022.get("X-FB-Video-Livehead");
                            if (list2 != null && !list2.isEmpty()) {
                                z = true;
                            }
                        }
                        this.A0E = true;
                    } else {
                        this.A00 = -1L;
                        jMin = -1;
                    }
                    z = false;
                    if (i7 >= 200) {
                    }
                    HashMap mapA023 = AbstractC141956kY.A02(c85823z9);
                    A00(c141986kb);
                    throw new C127345zI(c6ob2, null, null, mapA023, Util.A07, i7);
                }
                InterfaceC55897Rrz interfaceC55897Rrz = this.A04;
                if (interfaceC55897Rrz != null) {
                    interfaceC55897Rrz.CbL(this, AbstractC139646gE.A00(this.A03, z), true);
                }
                return jMin;
            } catch (TigonErrorException e) {
                throw new OlL(c6ob2, e, e.getMessage(), 2000, 1);
            } catch (InterruptedException e2) {
                throw new OlL(c6ob2, new IOException(e2), "Wait for network was interrupted", 2000, 1);
            }
        } catch (OlL e3) {
            A00(c141986kb);
            throw new OlL(c6ob2, e3, 2000, 1);
        }
    }

    @Override // p000X.InterfaceC165167nT
    public synchronized void D68() {
        FBHttpPriorityContext fBHttpPriorityContext;
        C141986kb c141986kb = this.A0C;
        if (c141986kb != null && (fBHttpPriorityContext = (FBHttpPriorityContext) c141986kb.A07) != null) {
            fBHttpPriorityContext.setVideoAsPaused();
            c141986kb.A06.updateHttpPriorityContext(fBHttpPriorityContext);
        }
    }

    @Override // p000X.InterfaceC165167nT
    public synchronized void D69() {
        FBHttpPriorityContext fBHttpPriorityContext;
        C141986kb c141986kb = this.A0C;
        if (c141986kb != null && (fBHttpPriorityContext = (FBHttpPriorityContext) c141986kb.A07) != null) {
            fBHttpPriorityContext.setVideoAsPlaying();
            c141986kb.A06.updateHttpPriorityContext(fBHttpPriorityContext);
        }
    }

    @Override // p000X.InterfaceC165167nT
    public synchronized void cancel() {
        C141986kb c141986kb = this.A0C;
        if (c141986kb != null) {
            c141986kb.A06.cancel();
        }
    }

    @Override // p000X.InterfaceC165177nU
    public void close() {
        C141986kb c141986kb;
        String str;
        C6OB c6obA00;
        boolean z;
        synchronized (this) {
            c141986kb = this.A0C;
            if (c141986kb != null) {
                C85943zL c85943zL = c141986kb.A02;
                str = c85943zL != null ? (String) c85943zL.A01.get(TraceFieldType.Protocol) : null;
            } else {
                str = null;
            }
            c6obA00 = this.A03;
            this.A0C = null;
            this.A03 = null;
            this.A09 = null;
            this.A01 = 0L;
            this.A00 = 0L;
            z = this.A0E;
            this.A0E = false;
        }
        try {
            A00(c141986kb);
        } finally {
            if (this.A04 != null && z) {
                if (str != null && c6obA00 != null) {
                    C53713QYu c53713QYu = new C53713QYu(c6obA00);
                    c53713QYu.A06 = new C6OD(C6OD.A00(c6obA00), str);
                    c6obA00 = c53713QYu.A00();
                }
                this.A04.CbD(this, c6obA00, true);
            }
        }
    }

    @Override // p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) throws IOException {
        C6OB c6ob;
        C141986kb c141986kb;
        long jSkip;
        int iMin;
        int i3;
        synchronized (this) {
            c6ob = this.A03;
            if (c6ob == null && this.A0C == null) {
                throw new OlL(c6ob, "Datasource not opened", 2);
            }
            c141986kb = this.A0C;
            this.A01 = 0L;
            long j = this.A00;
            iMin = j == -1 ? Math.min(i2, Integer.MAX_VALUE) : (int) Math.min(j, i2);
        }
        for (jSkip = this.A01; jSkip > 0; jSkip -= c141986kb.A05.skip(jSkip)) {
            try {
                AbstractC116205dI.A01(c141986kb);
            } catch (IOException e) {
                A00(c141986kb);
                throw new OlL(c6ob, e, e.getMessage(), 2000, 2);
            }
        }
        if (iMin == 0) {
            i3 = -1;
        } else {
            if (c141986kb == null) {
                AbstractC116205dI.A01(c141986kb);
                throw C0RU.createAndThrow();
            }
            i3 = c141986kb.A05.read(bArr, i, iMin);
            synchronized (this) {
                try {
                    long j2 = this.A00;
                    if (j2 != -1) {
                        this.A00 = j2 - i3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        InterfaceC55897Rrz interfaceC55897Rrz = this.A04;
        if (interfaceC55897Rrz != null) {
            interfaceC55897Rrz.BsL(this, c6ob, i3, true);
        }
        return i3;
    }
}
