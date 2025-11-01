package p000X;

import android.net.Uri;
import com.facebook.common.dextricks.Constants;
import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;
import com.facebook.exoplayer.monitor.VpsEventCallback;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.constants.BweAnnotationRequestType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RWO implements Runnable {
    public static final String __redex_internal_original_name = "DashLiveSegmentPrefetcher$SimplePrefetchTask";
    public final int A00;
    public final /* synthetic */ C115925cl A01;

    public RWO(C115925cl c115925cl, int i) {
        this.A01 = c115925cl;
        this.A00 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008c A[PHI: r37
      0x008c: PHI (r37v8 boolean) = (r37v1 boolean), (r37v9 boolean) binds: [B:23:0x008a, B:21:0x0086] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092 A[PHI: r37
      0x0092: PHI (r37v7 boolean) = (r37v1 boolean), (r37v8 boolean) binds: [B:23:0x008a, B:25:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0096 A[PHI: r37 r38
      0x0096: PHI (r37v2 boolean) = (r37v7 boolean), (r37v8 boolean) binds: [B:27:0x0094, B:25:0x0090] A[DONT_GENERATE, DONT_INLINE]
      0x0096: PHI (r38v0 boolean) = (r38v5 boolean), (r38v6 boolean) binds: [B:27:0x0094, B:25:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009c A[PHI: r37 r38
      0x009c: PHI (r37v6 boolean) = (r37v2 boolean), (r37v7 boolean) binds: [B:29:0x009a, B:27:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x009c: PHI (r38v4 boolean) = (r38v0 boolean), (r38v5 boolean) binds: [B:29:0x009a, B:27:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a0 A[PHI: r37 r38 r39
      0x00a0: PHI (r37v5 boolean) = (r37v2 boolean), (r37v6 boolean) binds: [B:29:0x009a, B:31:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r38v3 boolean) = (r38v0 boolean), (r38v4 boolean) binds: [B:29:0x009a, B:31:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r39v4 boolean) = (r39v1 boolean), (r39v5 boolean) binds: [B:29:0x009a, B:31:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6 A[PHI: r37 r38 r39
      0x00a6: PHI (r37v3 boolean) = (r37v5 boolean), (r37v6 boolean) binds: [B:33:0x00a4, B:31:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a6: PHI (r38v1 boolean) = (r38v3 boolean), (r38v4 boolean) binds: [B:33:0x00a4, B:31:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a6: PHI (r39v2 boolean) = (r39v4 boolean), (r39v5 boolean) binds: [B:33:0x00a4, B:31:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int A00(C52792PtS c52792PtS) {
        boolean z;
        int i;
        byte[] bArr;
        int i2;
        Uri uri;
        C6NL c6nl = null;
        C115925cl c115925cl = this.A01;
        C139536g3 c139536g3 = new C139536g3(c115925cl.A0C);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        AbrContextAwareConfiguration abrContextAwareConfiguration = c115925cl.A04;
        C115315be c115315be = c115925cl.A06;
        if (c115315be.shouldUseFreshAbrEvaluatorPerLivePrefetch) {
            C116015cw c116015cw = new C116015cw();
            C139526g2 c139526g2 = c52792PtS.A04;
            c116015cw.A05 = c139526g2.A04;
            c116015cw.A06 = c139526g2.A05;
            C52689Prh c52689Prh = c52792PtS.A03;
            if (c52689Prh != null && (uri = c52689Prh.A03) != null) {
                c116015cw.A04 = uri.getHost();
            }
            c116015cw.A00 = BweAnnotationRequestType.ANDROID_PREFETCH_VIDEO;
            abrContextAwareConfiguration = new AbrContextAwareConfiguration(c115315be, c115925cl.A05, c115925cl.A0I, c116015cw, true, true);
        }
        arrayListA0t.add(new C116035cz(null, abrContextAwareConfiguration).A02);
        C51832P5l c51832P5l = (C51832P5l) c52792PtS.A05;
        synchronized (c51832P5l) {
            C6NL c6nl2 = c51832P5l.A01;
            z = false;
            if (c6nl2 != null) {
                c6nl = c6nl2;
                z = true;
            }
        }
        VpsEventCallback vpsEventCallback = c52792PtS.A02;
        if (vpsEventCallback != null) {
            C139526g2 c139526g22 = c52792PtS.A04;
            RE5 re5 = new RE5(3);
            String str = c52792PtS.A07;
            AtomicBoolean atomicBooleanA1K = AbstractC36435HSq.A1K(false);
            AtomicBoolean atomicBooleanA1K2 = AbstractC36435HSq.A1K(false);
            String strA02 = AbstractC152207Ac.A00.A02();
            EnumC132956Mw enumC132956Mw = c52792PtS.A03.A05;
            if (z) {
                boolean z2 = true;
                if (!c6nl.A0T) {
                    z2 = false;
                    if (z) {
                        boolean z3 = true;
                        if (!c6nl.A0U) {
                            z3 = false;
                            if (z) {
                                boolean z4 = true;
                                if (!c6nl.A0V) {
                                    z4 = false;
                                    if (z) {
                                        boolean z5 = c6nl.A0Q;
                                        arrayListA0t.add(new C139576g7(null, null, vpsEventCallback, enumC132956Mw, new C6K4(), c139526g22, null, re5, null, str, strA02, null, null, atomicBooleanA1K, atomicBooleanA1K2, -1, c115925cl.A00, true, false, false, z2, z3, z4, z5, c115925cl.A0F, c115925cl.A0D));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        c139536g3.A00(arrayListA0t);
        C52689Prh c52689Prh2 = c52792PtS.A03;
        EnumC132956Mw enumC132956Mw2 = c52689Prh2.A05;
        if (enumC132956Mw2 == null) {
            enumC132956Mw2 = EnumC132956Mw.UNKNOWN;
        }
        int i3 = enumC132956Mw2.value;
        C139526g2 c139526g23 = c52792PtS.A04;
        String str2 = c115925cl.A08;
        C115915ck c115915ck = c115925cl.A0H;
        boolean z6 = c115925cl.A0A;
        int i4 = c115925cl.A01;
        InterfaceC161377h1 interfaceC161377h1 = c139536g3.A01;
        C52864Puk c52864Puk = C54243Qyv.A0B;
        AbstractC93764aE.A0j(1, c139526g23, str2, c115915ck);
        AbstractC152207Ac abstractC152207Ac = AbstractC152207Ac.A00;
        C54243Qyv c54243Qyv = new C54243Qyv();
        c54243Qyv.A00 = -1;
        c54243Qyv.A06 = c139526g23;
        c54243Qyv.A07 = str2;
        c54243Qyv.A02 = c115915ck;
        c54243Qyv.A04 = c139536g3;
        c54243Qyv.A05 = interfaceC161377h1;
        c54243Qyv.A03 = abstractC152207Ac;
        c54243Qyv.A0A = null;
        c54243Qyv.A08 = z6;
        c54243Qyv.A01 = i4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Map mapEmptyMap = Collections.emptyMap();
        Uri uri2 = c52689Prh2.A03;
        if (uri2 == null) {
            uri2 = Uri.EMPTY;
        }
        C132756Mc c132756Mc = c52689Prh2.A04;
        String str3 = C6PB.A00(c132756Mc).A07;
        int i5 = c132756Mc.A05;
        boolean z7 = false;
        C6OD c6od = new C6OD(C6OF.A02, new C6OE(c139526g23.A08), str3, null, null, null, "", "", null, null, c52689Prh2.A02, c52689Prh2.A01, -1, i3, -1, -1, -1, -1, -1, i5, -1L, c52689Prh2.A00, -1L, -1L, -1L, -1L, false, false, false, false, false, false);
        AbstractC116205dI.A04(uri2, "The uri must be set.");
        C6OB c6ob = new C6OB(uri2, c6od, null, mapEmptyMap, null, 1, 0, 0L, 0L, -1L);
        if (c115925cl.A0B) {
            String str4 = C6PB.A00(c132756Mc).A07;
            if (str4 != null) {
                AbstractC139646gE.A01(c6ob, AbstractC93724aA.A00(499), str4);
            }
            AbstractC139646gE.A01(c6ob, "x-fb-abr-bitrate", Integer.toString(i5));
            AbstractC139646gE.A01(c6ob, AbstractC93724aA.A00(1719), ConstantsKt.CAMERA_ID_BACK);
            AbstractC139646gE.A01(c6ob, "x-fb-abr-is-live", ConstantsKt.CAMERA_ID_BACK);
            AbstractC139646gE.A01(c6ob, "x-fb-abr-track-type", Integer.toString(enumC132956Mw2.value));
        }
        synchronized (c54243Qyv) {
            C139526g2 c139526g24 = c54243Qyv.A06;
            String str5 = c139526g24.A08;
            Uri uri3 = c6ob.A06;
            C24750yX.A0B(uri3);
            int i6 = (int) C6OD.A00(c6ob).A0C;
            int i7 = C6OD.A00(c6ob).A08;
            C51725OzN c51725OzN = new C51725OzN(uri3);
            c51725OzN.A00 = i6;
            c51725OzN.A01 = i7;
            c51725OzN.A02 = str5;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C52864Puk c52864Puk2 = C54243Qyv.A0B;
            synchronized (c52864Puk2) {
                try {
                    if (c52864Puk2.A00(c51725OzN) == null) {
                        C115915ck c115915ck2 = c54243Qyv.A02;
                        if (c115915ck2.A01(uri3, str5) == null) {
                            AbstractC152207Ac abstractC152207Ac2 = c54243Qyv.A03;
                            String str6 = c54243Qyv.A07;
                            boolean z8 = C6OD.A00(c6ob).A0U;
                            C6OD.A00(c6ob);
                            int i8 = z8 ? 8500 : 8000;
                            boolean z9 = C6OD.A00(c6ob).A0U;
                            C6OD.A00(c6ob);
                            int i9 = z9 ? c54243Qyv.A01 : 8000;
                            InterfaceC165187nV interfaceC165187nV = c54243Qyv.A04;
                            InterfaceC161377h1 interfaceC161377h12 = c54243Qyv.A05;
                            boolean z10 = c54243Qyv.A08;
                            C24750yX.A0H(abstractC152207Ac2, 1, str6);
                            C51727OzP c51727OzP = new C51727OzP();
                            c51727OzP.A04 = abstractC152207Ac2;
                            c51727OzP.A09 = str6;
                            c51727OzP.A00 = i8;
                            c51727OzP.A02 = i9;
                            c51727OzP.A03 = c115915ck2;
                            c51727OzP.A05 = interfaceC165187nV;
                            c51727OzP.A07 = interfaceC161377h12;
                            ((AbstractC54242Qyu) c51727OzP).A02 = null;
                            ((AbstractC54242Qyu) c51727OzP).A03 = null;
                            c51727OzP.A08 = null;
                            ((AbstractC54242Qyu) c51727OzP).A01 = -1;
                            ((AbstractC54242Qyu) c51727OzP).A00 = -1;
                            c51727OzP.A01 = -1;
                            c51727OzP.A0C = false;
                            c51727OzP.A0A = z10;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c52864Puk2.A01(c51727OzP, c51725OzN);
                            try {
                                C6OB c6obA00 = C54243Qyv.A00(c6ob, c54243Qyv, c139526g24.A04, c139526g24.A05, true);
                                C139526g2 c139526g25 = c54243Qyv.A06;
                                C24750yX.A0G(c139526g25, 1);
                                InterfaceC165187nV interfaceC165187nV2 = c51727OzP.A05;
                                if (interfaceC165187nV2 != null) {
                                    interfaceC165187nV2.CbJ(c6obA00, EnumC139586g8.NOT_CACHED);
                                }
                                synchronized (c51727OzP) {
                                    c51727OzP.A08 = null;
                                    ((AbstractC54242Qyu) c51727OzP).A01 = -1;
                                    ((AbstractC54242Qyu) c51727OzP).A00 = -1;
                                    c51727OzP.A01 = -1;
                                    c51727OzP.A0C = true;
                                }
                                InterfaceC165157nS interfaceC165157nSA01 = c51727OzP.A04.A01(c51727OzP.A05, c51727OzP.A07, c139526g25, c51727OzP.A09, c51727OzP.A00, c51727OzP.A02);
                                try {
                                    long jCf9 = interfaceC165157nSA01.Cf9(c6obA00);
                                    synchronized (c51727OzP) {
                                        c51727OzP.A02(c51727OzP.A05);
                                        int i10 = (int) jCf9;
                                        ((AbstractC54242Qyu) c51727OzP).A01 = i10;
                                        c51727OzP.A0B = AnonymousClass001.A1P(i10, -1);
                                        InterfaceC165157nS interfaceC165157nS = ((AbstractC54242Qyu) c51727OzP).A02;
                                        if (interfaceC165157nS != null) {
                                            Map mapBAo = interfaceC165157nS.BAo();
                                            C24750yX.A0C(mapBAo);
                                            List listA0y = AbstractC44810L6p.A0y(AbstractC93724aA.A00(916), mapBAo);
                                            if (listA0y != null && !listA0y.isEmpty()) {
                                                c51727OzP.A0B = true;
                                            }
                                        }
                                        ((AbstractC54242Qyu) c51727OzP).A00 = 0;
                                        int i11 = ((AbstractC54242Qyu) c51727OzP).A01;
                                        i = Constants.LOAD_RESULT_NEED_REOPTIMIZATION;
                                        if (i11 <= 1048576 && i11 >= 0) {
                                            i = i11;
                                        }
                                        bArr = new byte[i];
                                        ((AbstractC54242Qyu) c51727OzP).A02 = interfaceC165157nSA01;
                                        ((AbstractC54242Qyu) c51727OzP).A03 = bArr;
                                        c51727OzP.notifyAll();
                                    }
                                    while (c51727OzP.A0C && (i2 = ((AbstractC54242Qyu) c51727OzP).A00) < i && !z7) {
                                        int i12 = interfaceC165157nSA01.read(bArr, i2, i - i2);
                                        synchronized (c51727OzP) {
                                            if (i12 < 0) {
                                                ((AbstractC54242Qyu) c51727OzP).A01 = ((AbstractC54242Qyu) c51727OzP).A00;
                                                z7 = true;
                                            } else {
                                                ((AbstractC54242Qyu) c51727OzP).A00 += i12;
                                                if (i12 > 0) {
                                                    c51727OzP.notifyAll();
                                                }
                                            }
                                        }
                                    }
                                    synchronized (c51727OzP) {
                                        c51727OzP.A0C = false;
                                        if (((AbstractC54242Qyu) c51727OzP).A01 == ((AbstractC54242Qyu) c51727OzP).A00) {
                                            try {
                                                interfaceC165157nSA01.close();
                                            } catch (IOException unused) {
                                            }
                                            ((AbstractC54242Qyu) c51727OzP).A02 = null;
                                            C115915ck c115915ck3 = c51727OzP.A03;
                                            if (c115915ck3 != null) {
                                                c115915ck3.A00(uri3, c139526g25.A08, ((AbstractC54242Qyu) c51727OzP).A03, ((AbstractC54242Qyu) c51727OzP).A01);
                                            }
                                        }
                                        c51727OzP.notifyAll();
                                    }
                                } catch (IOException e) {
                                    InterfaceC165187nV interfaceC165187nV3 = c51727OzP.A05;
                                    if (interfaceC165187nV3 != null) {
                                        interfaceC165187nV3.CbE(e);
                                    }
                                    synchronized (c51727OzP) {
                                        c51727OzP.A0C = false;
                                        try {
                                            interfaceC165157nSA01.close();
                                        } catch (IOException unused2) {
                                        }
                                        ((AbstractC54242Qyu) c51727OzP).A02 = null;
                                        if (c51727OzP.A01 < 0) {
                                            c51727OzP.notifyAll();
                                            throw e;
                                        }
                                        c51727OzP.A08 = e;
                                        c51727OzP.notifyAll();
                                    }
                                }
                                c51727OzP.A05 = null;
                                return ((AbstractC54242Qyu) c51727OzP).A00;
                            } catch (IOException e2) {
                                synchronized (c52864Puk2) {
                                    c52864Puk2.A02(c51725OzN);
                                    throw e2;
                                }
                            }
                        }
                    }
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                BlockingQueue blockingQueue = this.A01.A0J;
                C52792PtS c52792PtS = (C52792PtS) blockingQueue.take();
                C52689Prh c52689Prh = c52792PtS.A03;
                Uri uri = c52689Prh.A03;
                if (c52792PtS.A06 == C0RG.A00) {
                    try {
                        int iA00 = A00(c52792PtS);
                        c52792PtS.A00(C0RG.A01);
                        Integer numValueOf = Integer.valueOf(this.A00);
                        Integer numValueOf2 = Integer.valueOf(iA00);
                        String str = c52689Prh.A06;
                        if (str == null) {
                            str = StrictModeDI.empty;
                        }
                        AbstractC103564sq.A02("DashLiveSegmentPrefetcher", "[thread=%d] Prefetch is done, fetched: %d, url=%s, cacheKey=%s", numValueOf, numValueOf2, uri, str);
                        C52796PtW c52796PtW = c52792PtS.A01;
                        if (c52796PtW != null) {
                            c52796PtW.A00();
                        }
                    } catch (IOException | RuntimeException e) {
                        if (e instanceof C127345zI) {
                            AbstractC93734aB.A1X("Invalid response happens while fetching %s", "DashLiveSegmentPrefetcher", e, new Object[]{uri});
                            c52792PtS.A00(C0RG.A0C);
                            int i = ((C127345zI) e).responseCode;
                            if (i != 410) {
                                AbstractC19000nL.A04("DashLiveSegmentPrefetcher", "Received HTTP error code %d while fetching %s", Integer.valueOf(i), uri);
                            } else {
                                VpsEventCallback vpsEventCallback = c52792PtS.A02;
                                if (vpsEventCallback != null) {
                                    vpsEventCallback.ADL(C50923Oh5.A00(c52792PtS.A04.A08, null, 410, -1, false));
                                }
                            }
                        } else {
                            int i2 = c52792PtS.A00 - 1;
                            c52792PtS.A00 = i2;
                            if (i2 > 0) {
                                AbstractC93734aB.A1X("Error happens while fetching %s retry remain: %d", "DashLiveSegmentPrefetcher", e, AnonymousClass001.A1a(uri, i2));
                                blockingQueue.add(c52792PtS);
                            } else {
                                c52792PtS.A00(C0RG.A0C);
                                AbstractC93734aB.A1X("Error happens while fetching %s", "DashLiveSegmentPrefetcher", e, new Object[]{uri});
                            }
                        }
                    }
                }
            } catch (InterruptedException e2) {
                AbstractC19000nL.A04("DashLiveSegmentPrefetcher", "Prefetch thread interrupted", e2);
                return;
            }
        }
    }
}
