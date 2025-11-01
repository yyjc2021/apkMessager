package p000X;

import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.util.Pair;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import com.facebook.proxygen.NetworkStatusMonitor;
import com.facebook.proxygen.SocketData;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.proxygen.utils.CircularEventLog;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SAE extends AbstractC88424Ab implements C4FV {
    public int A00;
    public int A01;
    public C58574TVu A02;
    public InterfaceC17960lN A03;
    public C0Js A04;
    public NetworkStatusMonitor A05;
    public CircularEventLog A06;
    public QuickPerformanceLogger A07;
    public String A08;
    public Map A09;
    public Map A0A;
    public Map A0B;
    public Map A0C;
    public Map A0D;
    public Map A0E;
    public Map A0F;
    public Set A0G;
    public Set A0H;
    public ScheduledExecutorService A0I;
    public ScheduledExecutorService A0J;
    public boolean A0K;
    public long A0L;
    public ScheduledFuture A0M;
    public ScheduledFuture A0N;
    public ScheduledFuture A0O;

    public static C58455TGw A00(C57103Sdu c57103Sdu, C58455TGw c58455TGw, Set set) {
        List list = c58455TGw.A02;
        if (list.isEmpty()) {
            return c58455TGw;
        }
        ArrayList arrayListA0r = C18O.A0r(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA0r.add(A00(c57103Sdu, (C58455TGw) it.next(), set));
        }
        C58438TFl c58438TFl = c58455TGw.A00;
        AbstractC57226SjD abstractC57226SjD = c58438TFl.A00;
        return new C58455TGw(new C58438TFl(abstractC57226SjD, c58438TFl.A01, c58438TFl.A02), c58455TGw.A01, arrayListA0r);
    }

    public static String A01(InterfaceC09780Mr interfaceC09780Mr) {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.setLength(0);
        List listBHq = interfaceC09780Mr.BHq();
        if (listBHq != null) {
            for (int i = 0; i < listBHq.size() && (str = (String) listBHq.get(i)) != null && sbA0k.length() + str.length() <= 1024; i++) {
                if (str.length() > 0) {
                    if (i != 0) {
                        sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                    }
                    sbA0k.append(str);
                }
            }
        }
        return sbA0k.toString();
    }

    public static String A02(String str, Map map) {
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return AnonymousClass001.A0c(str, map);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r11v0 X.SAE) */
    public static synchronized void A03(SAE sae) {
        SocketData[] inboundConnectionLevelTraceDataNative;
        int length;
        synchronized (sae) {
            if (C86133zg.A04.A03.get() && (inboundConnectionLevelTraceDataNative = sae.A05.getInboundConnectionLevelTraceDataNative()) != null && (length = inboundConnectionLevelTraceDataNative.length) != 0 && !sae.A0H.isEmpty()) {
                C58574TVu c58574TVu = sae.A02;
                if (c58574TVu != null) {
                    int i = 0;
                    do {
                        SocketData socketData = inboundConnectionLevelTraceDataNative[i];
                        C57277SkA c57277SkA = c58574TVu.A0C;
                        Long lValueOf = Long.valueOf(socketData.mTime);
                        Integer numValueOf = Integer.valueOf(socketData.mPort);
                        Integer numValueOf2 = Integer.valueOf(socketData.mBytes);
                        Long lValueOf2 = Long.valueOf(socketData.mStreamID);
                        TFs tFs = new TFs();
                        tFs.A03 = lValueOf;
                        tFs.A01 = numValueOf;
                        tFs.A00 = numValueOf2;
                        tFs.A02 = lValueOf2;
                        c57277SkA.A07.A0E.post(new RunnableC59646Tuc(tFs, c57277SkA));
                        i++;
                    } while (i < length);
                }
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r10v0 X.SAE) */
    public static synchronized void A04(SAE sae) {
        SocketData[] outboundConnectionLevelTraceDataNative;
        int length;
        synchronized (sae) {
            if (C86133zg.A04.A03.get() && (outboundConnectionLevelTraceDataNative = sae.A05.getOutboundConnectionLevelTraceDataNative()) != null && (length = outboundConnectionLevelTraceDataNative.length) != 0 && !sae.A0H.isEmpty()) {
                C58574TVu c58574TVu = sae.A02;
                if (c58574TVu != null) {
                    int i = 0;
                    do {
                        SocketData socketData = outboundConnectionLevelTraceDataNative[i];
                        C57276Sk9 c57276Sk9 = c58574TVu.A0D;
                        Long lValueOf = Long.valueOf(socketData.mTime);
                        Integer numValueOf = Integer.valueOf(socketData.mPort);
                        Integer numValueOf2 = Integer.valueOf(socketData.mBytes);
                        TFo tFo = new TFo();
                        tFo.A02 = lValueOf;
                        tFo.A01 = numValueOf;
                        tFo.A00 = numValueOf2;
                        c57276Sk9.A06.A0E.post(new RunnableC59647Tud(tFo, c57276Sk9));
                        i++;
                    } while (i < length);
                }
            }
        }
    }

    public synchronized void A05(TE3 te3) {
        C58574TVu c58574TVu;
        long j = te3.A06;
        Long lValueOf = Long.valueOf(j);
        long j2 = te3.A0F - j;
        Long lValueOf2 = j2 > 0 ? Long.valueOf(j2) : null;
        long j3 = te3.A0H;
        Long lValueOf3 = j3 > 0 ? Long.valueOf(j3 - j) : null;
        Long lValueOf4 = j3 > 0 ? Long.valueOf(te3.A0A) : null;
        Long lValueOf5 = j3 > 0 ? Long.valueOf(te3.A0B) : null;
        Long lValueOf6 = Long.valueOf(te3.A09);
        Long lValueOf7 = j3 > 0 ? Long.valueOf(te3.A0J) : null;
        Long lValueOf8 = j3 > 0 ? Long.valueOf(te3.A07) : null;
        Long lValueOf9 = j3 > 0 ? Long.valueOf(te3.A08) : null;
        String str = te3.A0P;
        Integer numValueOf = j3 > 0 ? Integer.valueOf(te3.A00) : null;
        Long lValueOf10 = Long.valueOf(te3.A02);
        Long lValueOf11 = Long.valueOf(te3.A01);
        Long lValueOf12 = Long.valueOf(te3.A04);
        Long lValueOf13 = Long.valueOf(te3.A03);
        Boolean boolValueOf = Boolean.valueOf(te3.A0S);
        Map map = te3.A0R;
        String strA00 = AbstractC76793hO.A00(234);
        String strA02 = A02(strA00, map);
        Boolean boolValueOf2 = strA02 != null ? Boolean.valueOf(Boolean.parseBoolean(strA02)) : null;
        String strA022 = A02("rlr_in_kbps", map);
        Integer numValueOf2 = strA022 != null ? Integer.valueOf(Integer.parseInt(strA022)) : null;
        String str2 = te3.A0K;
        String str3 = te3.A0O;
        Integer num = te3.A0U ? 1 : null;
        String strA023 = A02(TraceFieldType.VideoId, map);
        String strA002 = AbstractC76793hO.A00(692);
        String strA024 = A02(strA002, map);
        Integer numValueOf3 = strA024 != null ? Integer.valueOf(Integer.parseInt(strA024)) : null;
        String strA003 = AbstractC76793hO.A00(237);
        String strA025 = A02(strA003, map);
        String strA004 = AbstractC76793hO.A00(236);
        String strA026 = A02(strA004, map);
        Long lA0c = strA026 != null ? C18O.A0c(strA026) : null;
        String strA027 = A02("video_duration_ms", map);
        Long lA0c2 = strA027 != null ? C18O.A0c(strA027) : null;
        String str4 = te3.A0Q;
        String strA005 = AbstractC76793hO.A00(392);
        String strA028 = A02(strA005, map);
        Long lA0c3 = strA028 != null ? C18O.A0c(strA028) : null;
        Long lValueOf14 = Long.valueOf(te3.A0G);
        Long lValueOf15 = Long.valueOf(te3.A0D);
        Long lValueOf16 = Long.valueOf(te3.A0C);
        String str5 = te3.A0L;
        String str6 = te3.A0N;
        String str7 = te3.A0M;
        Boolean boolValueOf3 = Boolean.valueOf(te3.A0T);
        Long lValueOf17 = Long.valueOf(te3.A0E);
        Integer numValueOf4 = Integer.valueOf(te3.A05);
        Long lValueOf18 = Long.valueOf(te3.A0I);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashSet hashSetA0y = AnonymousClass001.A0y(new String[]{strA00, "rlr_in_kbps", TraceFieldType.VideoId, strA002, strA003, strA004, "video_duration_ms", strA005});
        if (map != null) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                if (!hashSetA0y.contains(entryA13.getKey())) {
                    String strA0j = AnonymousClass001.A0j(entryA13);
                    String strA0i = AnonymousClass001.A0i(entryA13);
                    C58431TFc c58431TFc = new C58431TFc();
                    c58431TFc.A00 = strA0j;
                    c58431TFc.A01 = strA0i;
                    arrayListA0t.add(c58431TFc);
                }
            }
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        TG9 tg9 = new TG9();
        tg9.A0N = lValueOf;
        tg9.A0E = lValueOf2;
        tg9.A0L = lValueOf3;
        tg9.A0O = lValueOf4;
        tg9.A0P = lValueOf5;
        tg9.A0F = lValueOf6;
        tg9.A0Q = lValueOf7;
        tg9.A0B = lValueOf8;
        tg9.A0D = lValueOf9;
        tg9.A0U = str;
        tg9.A04 = numValueOf;
        tg9.A0H = lValueOf10;
        tg9.A0G = lValueOf11;
        tg9.A0K = lValueOf12;
        tg9.A0J = lValueOf13;
        tg9.A00 = boolValueOf;
        tg9.A02 = boolValueOf2;
        tg9.A05 = numValueOf2;
        tg9.A0T = str2;
        tg9.A0Y = str3;
        tg9.A03 = num;
        tg9.A0a = strA023;
        tg9.A07 = numValueOf3;
        tg9.A0b = strA025;
        tg9.A0S = lA0c;
        tg9.A0R = lA0c2;
        tg9.A0Z = str4;
        tg9.A08 = lA0c3;
        tg9.A0I = lValueOf14;
        tg9.A0A = lValueOf15;
        tg9.A09 = lValueOf16;
        tg9.A0V = str5;
        tg9.A0X = str6;
        tg9.A0W = str7;
        tg9.A01 = boolValueOf3;
        tg9.A0C = lValueOf17;
        tg9.A06 = numValueOf4;
        tg9.A0M = lValueOf18;
        tg9.A0d = arrayListA0t;
        tg9.A0c = arrayListA0t2;
        if (!this.A0H.isEmpty() && (c58574TVu = this.A02) != null) {
            C57283SkH c57283SkH = c58574TVu.A08;
            c57283SkH.A0h.A0E.post(new RunnableC59643TuZ(tg9, c57283SkH));
        }
    }

    public synchronized void A06(C58440TFn c58440TFn) {
        C58574TVu c58574TVu;
        if (!this.A0H.isEmpty() && (c58574TVu = this.A02) != null) {
            C57275Sk8 c57275Sk8 = c58574TVu.A0B;
            Long l = c58440TFn.A01;
            String str = c58440TFn.A02;
            Float f = c58440TFn.A00;
            C58440TFn c58440TFn2 = new C58440TFn();
            c58440TFn2.A01 = l;
            c58440TFn2.A02 = str;
            c58440TFn2.A00 = f;
            c57275Sk8.A06.A0E.post(new RunnableC59645Tub(c58440TFn2, c57275Sk8));
        }
    }

    public void A07(InterfaceC09780Mr interfaceC09780Mr) {
        if (this.A0H.isEmpty()) {
            return;
        }
        long jBLs = (interfaceC09780Mr.BLs() << 16) & QplEventsProvider.UNIQUE_ID_MASK;
        if (!interfaceC09780Mr.BcP()) {
            jBLs |= QplEventsProvider.SUSPECT_TIMESTAMP_FLAG;
        }
        String strA01 = A01(interfaceC09780Mr);
        C57292Ske c57292Ske = this.A02.A07;
        Integer num = C0RG.A0C;
        Long lValueOf = Long.valueOf(interfaceC09780Mr.B10());
        Integer numValueOf = Integer.valueOf(Process.myTid());
        Integer numValueOf2 = Integer.valueOf(interfaceC09780Mr.BLs());
        Integer numValueOf3 = Integer.valueOf(interfaceC09780Mr.getMarkerId());
        Long lValueOf2 = Long.valueOf(jBLs);
        c57292Ske.A01(new C58536TMg(num, numValueOf, numValueOf2, numValueOf3, null, lValueOf, lValueOf2, null, null, null));
        if (strA01.isEmpty()) {
            return;
        }
        c57292Ske.A01(new C58536TMg(C0RG.A15, Integer.valueOf(Process.myTid()), Integer.valueOf(interfaceC09780Mr.BLs()), Integer.valueOf(interfaceC09780Mr.getMarkerId()), null, Long.valueOf(interfaceC09780Mr.B10()), lValueOf2, null, "TAGS", strA01));
    }

    /* JADX WARN: Removed duplicated region for block: B:192:0x0192 A[Catch: all -> 0x032f, TryCatch #11 {, blocks: (B:135:0x0005, B:136:0x0017, B:138:0x001b, B:139:0x002d, B:141:0x0036, B:143:0x0040, B:144:0x004c, B:146:0x0055, B:147:0x0056, B:148:0x0060, B:150:0x0066, B:151:0x0081, B:153:0x0089, B:154:0x008d, B:156:0x0093, B:157:0x009d, B:158:0x00a2, B:160:0x00b4, B:187:0x015c, B:189:0x0178, B:193:0x0197, B:195:0x01a1, B:196:0x01ad, B:197:0x01af, B:198:0x01c8, B:199:0x01cb, B:200:0x020f, B:202:0x0215, B:203:0x0229, B:205:0x022f, B:206:0x023d, B:208:0x024b, B:209:0x0267, B:210:0x0268, B:211:0x0283, B:212:0x028f, B:213:0x0292, B:214:0x02a5, B:216:0x02ab, B:217:0x02b4, B:219:0x02bb, B:221:0x02c4, B:227:0x0308, B:226:0x02f3, B:225:0x02dd, B:228:0x030b, B:192:0x0192, B:191:0x0187, B:233:0x031c, B:234:0x0325, B:161:0x00ba, B:174:0x00e1, B:183:0x0101, B:185:0x011f, B:186:0x0122, B:232:0x0312, B:140:0x0032, B:176:0x00e4, B:177:0x00ec, B:181:0x00f9, B:182:0x00fa, B:231:0x0311, B:178:0x00ed, B:162:0x00c0, B:163:0x00c9, B:167:0x00d6, B:168:0x00d7, B:171:0x00de, B:164:0x00ca, B:145:0x004d), top: B:253:0x0003, inners: #1, #2, #3, #5, #10, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x01a1 A[Catch: all -> 0x032f, TRY_LEAVE, TryCatch #11 {, blocks: (B:135:0x0005, B:136:0x0017, B:138:0x001b, B:139:0x002d, B:141:0x0036, B:143:0x0040, B:144:0x004c, B:146:0x0055, B:147:0x0056, B:148:0x0060, B:150:0x0066, B:151:0x0081, B:153:0x0089, B:154:0x008d, B:156:0x0093, B:157:0x009d, B:158:0x00a2, B:160:0x00b4, B:187:0x015c, B:189:0x0178, B:193:0x0197, B:195:0x01a1, B:196:0x01ad, B:197:0x01af, B:198:0x01c8, B:199:0x01cb, B:200:0x020f, B:202:0x0215, B:203:0x0229, B:205:0x022f, B:206:0x023d, B:208:0x024b, B:209:0x0267, B:210:0x0268, B:211:0x0283, B:212:0x028f, B:213:0x0292, B:214:0x02a5, B:216:0x02ab, B:217:0x02b4, B:219:0x02bb, B:221:0x02c4, B:227:0x0308, B:226:0x02f3, B:225:0x02dd, B:228:0x030b, B:192:0x0192, B:191:0x0187, B:233:0x031c, B:234:0x0325, B:161:0x00ba, B:174:0x00e1, B:183:0x0101, B:185:0x011f, B:186:0x0122, B:232:0x0312, B:140:0x0032, B:176:0x00e4, B:177:0x00ec, B:181:0x00f9, B:182:0x00fa, B:231:0x0311, B:178:0x00ed, B:162:0x00c0, B:163:0x00c9, B:167:0x00d6, B:168:0x00d7, B:171:0x00de, B:164:0x00ca, B:145:0x004d), top: B:253:0x0003, inners: #1, #2, #3, #5, #10, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0178 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A08(File file) {
        String absolutePath;
        String str;
        String str2;
        Map map;
        ArrayList arrayListA0v;
        String str3;
        if (file == null) {
            C70483Lf.A01(this.A07, "NullExtraDataFile", "Trace Start");
            C18960nH.A0E("TransientArrowTigonLigerDataCollector", "Data file is null! not starting data collection!");
        } else {
            String str4 = this.A08;
            if (str4 == null) {
                C70483Lf.A01(this.A07, "NullProcessName", "Trace Start");
                C18960nH.A0E("TransientArrowTigonLigerDataCollector", "Process name is null! Not collecting a TA Trace!!!");
            } else {
                try {
                    absolutePath = file.getCanonicalPath();
                } catch (IOException unused) {
                    absolutePath = file.getAbsolutePath();
                }
                Set set = this.A0G;
                if (set.isEmpty()) {
                    str = "TransientArrowTigonLigerDataCollector";
                    try {
                        Map map2 = this.A0E;
                        NetworkStatusMonitor networkStatusMonitor = this.A05;
                        C00z c00zA00 = C00z.A00();
                        synchronized (c00zA00) {
                            str2 = c00zA00.A01;
                            if (str2.equals("UNKNOWN_TRACEID")) {
                                str2 = "UNKNOWN_SESSIONID";
                            }
                        }
                        AnonymousClass001.A1B(absolutePath, networkStatusMonitor.startConnectionLevelTracingNative(str2), map2);
                        C86133zg.A04.A03.set(true);
                        long jNow = this.A04.now();
                        long jA0P = jNow - AbstractC56224RyX.A0P(absolutePath, map2);
                        this.A0L = jA0P;
                        if (Math.abs(jA0P) > 10000) {
                            AnonymousClass001.A1B(absolutePath, jNow, map2);
                        }
                        ScheduledExecutorService scheduledExecutorService = this.A0J;
                        RunnableC59637TuS runnableC59637TuS = new RunnableC59637TuS(this, absolutePath);
                        long j = this.A01;
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        this.A0M = scheduledExecutorService.scheduleWithFixedDelay(runnableC59637TuS, j, j, timeUnit);
                        this.A0O = scheduledExecutorService.scheduleAtFixedRate(new Tt9(this), 0L, j, timeUnit);
                        this.A0N = this.A0I.scheduleWithFixedDelay(new TtA(this), 10L, 10L, TimeUnit.SECONDS);
                        AnonymousClass001.A1B(absolutePath, SystemClock.elapsedRealtime(), this.A0C);
                        AnonymousClass001.A1B(absolutePath, this.A03.now(), this.A0F);
                        if (Build.VERSION.SDK_INT < 29) {
                        }
                        C18N.A1N(absolutePath, this.A0A, 0);
                        if (this.A0K) {
                        }
                        set.add(absolutePath);
                    } catch (Throwable unused2) {
                        C70483Lf.A01(this.A07, "NetworkStatusMonitorFailedToStart", "Trace Start");
                        C86133zg.A04.A03.set(false);
                    }
                } else {
                    A03(this);
                    A04(this);
                    Pair pairA00 = C86133zg.A00();
                    synchronized (C58520TKq.class) {
                        C58520TKq.A01.A00 = AnonymousClass001.A0t();
                    }
                    List list = (List) pairA00.first;
                    Iterator itA12 = AnonymousClass001.A12(this.A0A);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        entryA13.setValue(Integer.valueOf(AnonymousClass001.A02(entryA13.getValue()) + AnonymousClass001.A02(pairA00.second)));
                    }
                    if (!this.A0H.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            A05((TE3) it.next());
                        }
                        this.A02.A0A();
                    }
                    str = "TransientArrowTigonLigerDataCollector";
                    long jNow2 = this.A04.now();
                    long j2 = this.A0L;
                    if (Math.abs(j2) > 10000) {
                        AnonymousClass001.A1B(absolutePath, jNow2, this.A0E);
                    } else {
                        AnonymousClass001.A1B(absolutePath, jNow2 - j2, this.A0E);
                    }
                    try {
                        NetworkStatusMonitor networkStatusMonitor2 = this.A05;
                        networkStatusMonitor2.stopConnectionLevelTracing();
                        C00z c00zA002 = C00z.A00();
                        synchronized (c00zA002) {
                            str3 = c00zA002.A01;
                            if (str3.equals("UNKNOWN_TRACEID")) {
                                str3 = "UNKNOWN_SESSIONID";
                            }
                        }
                        networkStatusMonitor2.startConnectionLevelTracingNative(str3);
                        AnonymousClass001.A1B(absolutePath, SystemClock.elapsedRealtime(), this.A0C);
                        AnonymousClass001.A1B(absolutePath, this.A03.now(), this.A0F);
                        if (Build.VERSION.SDK_INT < 29) {
                            try {
                                AnonymousClass001.A1B(absolutePath, SystemClock.currentGnssTimeClock().millis(), this.A0D);
                            } catch (Exception e) {
                                C18960nH.A0Q(str, e, "Failed to get GNSS Time!");
                                AnonymousClass001.A1B(absolutePath, 0L, this.A0D);
                            }
                        } else {
                            AnonymousClass001.A1B(absolutePath, 0L, this.A0D);
                        }
                        C18N.A1N(absolutePath, this.A0A, 0);
                        if (this.A0K) {
                            String strA0e = AbstractC10760Rg.A0e(str4, ".arrow", '-', Process.myPid());
                            try {
                                C58574TVu c58574TVu = this.A02;
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(new File(file.getParent(), strA0e));
                                    C57103Sdu c57103Sdu = new C57103Sdu();
                                    c57103Sdu.A00 = AnonymousClass001.A0w();
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    C57247SjZ c57247SjZ = c58574TVu.A00;
                                    FileChannel channel = fileOutputStream.getChannel();
                                    TMK tmk = new TMK();
                                    tmk.A08 = false;
                                    tmk.A07 = false;
                                    tmk.A00 = c57247SjZ;
                                    C57104Sdv c57104Sdv = new C57104Sdv();
                                    c57104Sdv.A00 = c57247SjZ;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    tmk.A01 = c57104Sdv;
                                    tmk.A05 = AnonymousClass001.A0t();
                                    Sl3 sl3 = new Sl3();
                                    sl3.A00 = 0L;
                                    sl3.A01 = channel;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    tmk.A02 = sl3;
                                    tmk.A03 = AnonymousClass001.A0t();
                                    Iterator it2 = AnonymousClass001.A0v(c57247SjZ.A00.keySet()).iterator();
                                    while (it2.hasNext()) {
                                        C56479S9r c56479S9r = (C56479S9r) it2.next();
                                        List list2 = ((AbstractC58418TEj) c56479S9r).A00;
                                        ArrayList arrayListA0r = C18O.A0r(list2);
                                        HashSet hashSetA0x = AnonymousClass001.A0x();
                                        Iterator it3 = list2.iterator();
                                        while (it3.hasNext()) {
                                            arrayListA0r.add(A00(c57103Sdu, (C58455TGw) it3.next(), hashSetA0x));
                                        }
                                        ArrayList arrayListA0m = AbstractC56224RyX.A0m(hashSetA0x);
                                        Iterator it4 = hashSetA0x.iterator();
                                        if (it4.hasNext()) {
                                            Long l = (Long) it4.next();
                                            long jLongValue = l.longValue();
                                            c57103Sdu.A00.get(l);
                                            throw new C56839SYc(AbstractC10760Rg.A0X("Dictionary for ", jLongValue, " not found"));
                                        }
                                        tmk.A03.add(arrayListA0m);
                                        List list3 = tmk.A05;
                                        int i = c56479S9r.A00;
                                        C56479S9r c56479S9r2 = new C56479S9r(list2, ((AbstractC58418TEj) c56479S9r).A01);
                                        c56479S9r2.A00 = i;
                                        c56479S9r2.A01 = list2;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        list3.add(c56479S9r2);
                                    }
                                    tmk.A04 = AnonymousClass001.A0t();
                                    tmk.A06 = AnonymousClass001.A0t();
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    String canonicalPath = file.getCanonicalPath();
                                    c58574TVu.A0K.add(canonicalPath);
                                    Map map3 = c58574TVu.A0J;
                                    map3.put(canonicalPath, tmk);
                                    c58574TVu.A0H.put(canonicalPath, fileOutputStream);
                                    if (map3.containsKey(absolutePath)) {
                                        TMK.A01((TMK) map3.get(absolutePath));
                                    }
                                    this.A0H.add(absolutePath);
                                } catch (C56839SYc | IOException e2) {
                                    c58574TVu.A0C(e2.getMessage());
                                }
                            } catch (C56839SYc e3) {
                                C18960nH.A0H(str, "Failed when creating arrow file: ", e3);
                                map = this.A09;
                                arrayListA0v = AnonymousClass001.A0v(Collections.singletonList(AbstractC10760Rg.A1C("Failed to create arrow file: ", e3)));
                                map.put(absolutePath, arrayListA0v);
                                set.add(absolutePath);
                            } catch (IOException e4) {
                                C18960nH.A0H(str, "Failed when creating arrow file: ", e4);
                                map = this.A09;
                                arrayListA0v = AnonymousClass001.A0v(Collections.singletonList(AbstractC10760Rg.A1C("Failed to create arrow file: ", e4)));
                                map.put(absolutePath, arrayListA0v);
                                set.add(absolutePath);
                            } catch (Exception e5) {
                                C18960nH.A0H(str, "Failed when creating arrow file: ", e5);
                                map = this.A09;
                                arrayListA0v = AnonymousClass001.A0v(Collections.singletonList(AbstractC10760Rg.A1C("Encountered an exception: ", e5)));
                                map.put(absolutePath, arrayListA0v);
                                set.add(absolutePath);
                            }
                        }
                        set.add(absolutePath);
                    } catch (Throwable unused3) {
                        C70483Lf.A01(this.A07, "NetworkStatusMonitorFailedToStart", "Trace Start");
                        C86133zg.A04.A03.set(false);
                    }
                }
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstInlineVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected instance arg in invoke
        	at jadx.core.dex.visitors.ConstInlineVisitor.addExplicitCast(ConstInlineVisitor.java:285)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceArg(ConstInlineVisitor.java:267)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceConst(ConstInlineVisitor.java:177)
        	at jadx.core.dex.visitors.ConstInlineVisitor.checkInsn(ConstInlineVisitor.java:110)
        	at jadx.core.dex.visitors.ConstInlineVisitor.process(ConstInlineVisitor.java:55)
        	at jadx.core.dex.visitors.ConstInlineVisitor.visit(ConstInlineVisitor.java:47)
        */
    public synchronized void A09(java.io.File r41) {
        /*
            Method dump skipped, instructions count: 976
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.SAE.A09(java.io.File):void");
    }

    @Override // p000X.C4FV
    public boolean Bc6(File file) throws IOException {
        String absolutePath;
        if (file == null) {
            return false;
        }
        Set set = this.A0G;
        try {
            absolutePath = file.getCanonicalPath();
        } catch (IOException unused) {
            absolutePath = file.getAbsolutePath();
        }
        return set.contains(absolutePath);
    }

    @Override // p000X.C4FV
    public synchronized void DBy(File file) {
        A08(file);
    }

    @Override // p000X.C4FV
    public synchronized void DDF(File file) {
        A09(file);
    }
}
