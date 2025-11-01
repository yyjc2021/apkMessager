package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.2pC */
/* loaded from: classes2.dex */
public final class C60742pC extends AbstractC68693Cq {
    public long A00;
    public C60732pA A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public C60372oZ A08;
    public boolean A09;
    public final long A0A;
    public final Context A0B;
    public final C0Js A0C;
    public final AbstractC677835r A0D;
    public final AnonymousClass027 A0E;
    public final C08240Eg A0F;
    public final InterfaceC76513fS A0G;
    public final String A0H;
    public final Map A0I;
    public final Queue A0J;
    public final Executor A0K;
    public final C2pB A0L;
    public final AbstractC19810oj A0M;

    public C60742pC(Context context, C2pB c2pB, C60372oZ c60372oZ, AbstractC677835r abstractC677835r, C60732pA c60732pA, AnonymousClass027 anonymousClass027, AbstractC19810oj abstractC19810oj, C08240Eg c08240Eg, String str, Executor executor, boolean z) {
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.A00;
        C24750yX.A0C(realtimeSinceBootClock);
        this.A0C = realtimeSinceBootClock;
        this.A0B = context;
        this.A0I = new HashMap();
        this.A0J = new LinkedList();
        this.A0M = abstractC19810oj;
        this.A0G = C60402oc.A00(context);
        this.A0E = anonymousClass027;
        this.A0F = c08240Eg;
        this.A0K = executor;
        this.A0D = abstractC677835r;
        Function1 function1 = c60732pA.A00;
        C1DO c1do = C1DO.A0A;
        C24750yX.A0D(c1do);
        this.A0A = ((Number) function1.invoke(c1do)).longValue();
        this.A0L = c2pB;
        this.A0H = str;
        this.A09 = z;
        this.A08 = c60372oZ;
        this.A01 = c60732pA;
    }

    public static final String A00(List list) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator it = list.iterator();
        boolean z = true;
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (z) {
                z = false;
            } else {
                sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            }
            sbA0k.append(strA0h);
        }
        return C24750yX.A03(sbA0k);
    }

    private final synchronized void A01(int i) {
        this.A0I.remove(Integer.valueOf(i));
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r6v0 X.2pC) */
    public static final synchronized void A02(final C60742pC c60742pC) {
        synchronized (c60742pC) {
            Queue queue = c60742pC.A0J;
            queue.isEmpty();
            if (!c60742pC.A04 && !queue.isEmpty() && !c60742pC.A02) {
                final C3I0 c3i0 = (C3I0) queue.remove();
                AbstractC677835r abstractC677835r = c60742pC.A0D;
                if (abstractC677835r != null) {
                    if (c3i0 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    abstractC677835r.A0K(c3i0.A02);
                } else if (c3i0 == null) {
                    throw AnonymousClass001.A0O();
                }
                A00(AnonymousClass001.A0v(c3i0.A02.A02));
                c60742pC.A04 = true;
                try {
                    if (!c60742pC.A03) {
                        try {
                            c60742pC.A0G.CmQ(new InterfaceC76733fw() { // from class: X.3Uv
                                @Override // p000X.InterfaceC76053eQ
                                public /* bridge */ /* synthetic */ void CWN(Object obj) {
                                    final C3LD c3ld = (C3LD) obj;
                                    C24750yX.A0G(c3ld, 0);
                                    final C60742pC c60742pC2 = this.A00;
                                    synchronized (c60742pC2) {
                                        int i = ((C37H) c3ld).A01;
                                        boolean z = true;
                                        if (i != 2 && i != 1 && i != 4) {
                                            z = false;
                                        }
                                        c60742pC2.A02 = z;
                                    }
                                    c60742pC2.A0K.execute(new Runnable() { // from class: X.3Yb
                                        public static final String __redex_internal_original_name = "GooglePlayDownloader$registerInstallManagerListener$1$onStateUpdate$2";

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C60742pC c60742pC3 = c60742pC2;
                                            C3LD c3ld2 = c3ld;
                                            synchronized (c60742pC3) {
                                                C60742pC.A03(c60742pC3, c3ld2, true);
                                                C60742pC.A02(c60742pC3);
                                            }
                                        }
                                    });
                                }
                            });
                            c60742pC.A03 = true;
                        } catch (SecurityException e) {
                            C18960nH.A0Q("GooglePlayDownloader", e, "unable to register listener");
                        }
                    }
                    if (!c60742pC.A06) {
                        c60742pC.A06 = true;
                        Set setAtn = c60742pC.A0G.Atn();
                        C24750yX.A0C(setAtn);
                        Iterator it = setAtn.iterator();
                        while (it.hasNext()) {
                            String strA0h = AnonymousClass001.A0h(it);
                            if (AbstractC066707j.A00(strA0h) < 0) {
                                C18960nH.A0G("GooglePlayDownloader", AbstractC10760Rg.A0Z("Unknown module name received from Google sessionState: ", strA0h));
                            }
                            C02C.A06.A00().A01(strA0h, C0RG.A0C);
                        }
                    }
                    if (!c60742pC.A07 && !c60742pC.A05) {
                        c60742pC.A02 = true;
                        c60742pC.A05 = true;
                        c60742pC.A0K.execute(new Runnable() { // from class: X.3XG
                            public static final String __redex_internal_original_name = "GooglePlayDownloader$refreshAppModuleCacheManagerFromSessionStates$1$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                C60742pC c60742pC2 = this.A00;
                                AnonymousClass416 anonymousClass416BDP = c60742pC2.A0G.BDP();
                                C24750yX.A0C(anonymousClass416BDP);
                                anonymousClass416BDP.A09(new O3U(c60742pC2, 2), c60742pC2.A0K);
                            }
                        });
                    }
                    c60742pC.A0K.execute(new Runnable() { // from class: X.3Ya
                        public static final String __redex_internal_original_name = "GooglePlayDownloader$getRunnable$1";

                        @Override // java.lang.Runnable
                        public void run() throws InterruptedException {
                            C60742pC c60742pC2 = c60742pC;
                            AbstractC677835r abstractC677835r2 = c60742pC2.A0D;
                            if (abstractC677835r2 != null) {
                                abstractC677835r2.A0H(c3i0.A02);
                            }
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C3I0 c3i02 = c3i0;
                            C3L3 c3l3 = c3i02.A02;
                            Iterator it2 = c3l3.A02.iterator();
                            boolean z = false;
                            while (it2.hasNext()) {
                                String strA0h2 = AnonymousClass001.A0h(it2);
                                if (!C02A.A03.A00().A08(strA0h2)) {
                                    arrayListA0t.add(strA0h2);
                                    z = true;
                                }
                            }
                            if (z) {
                                C3Up c3Up = new C3Up(c3i02, c60742pC2);
                                C68643Cd c68643Cd = new C68643Cd();
                                c68643Cd.A00 = AnonymousClass001.A0v(arrayListA0t);
                                c68643Cd.A01 = AnonymousClass001.A0v(arrayListA0t2);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (abstractC677835r2 != null) {
                                    int i = c3l3.A00;
                                    List list = c68643Cd.A00;
                                    C24750yX.A0C(list);
                                    abstractC677835r2.A0O(list, i);
                                }
                                C0Js c0Js = c60742pC2.A0C;
                                long jNow = c0Js.now() - c60742pC2.A00;
                                long j = c60742pC2.A0A;
                                if (jNow < j) {
                                    try {
                                        Thread.sleep(j - jNow);
                                    } catch (InterruptedException e2) {
                                        C18960nH.A0H("GooglePlayDownloader", "Interrupted while waiting between subsequent download attempts", e2);
                                    }
                                }
                                c60742pC2.A00 = c0Js.now();
                                AnonymousClass416 anonymousClass416DCG = c60742pC2.A0G.DCG(c68643Cd);
                                C24750yX.A0C(anonymousClass416DCG);
                                CountDownLatch countDownLatch = new CountDownLatch(1);
                                Executor executor = c60742pC2.A0K;
                                anonymousClass416DCG.A09(c3Up, executor);
                                anonymousClass416DCG.A09(new O3U(countDownLatch, 1), executor);
                                try {
                                    countDownLatch.await(30L, TimeUnit.SECONDS);
                                } catch (InterruptedException unused) {
                                }
                                if (!anonymousClass416DCG.A0E()) {
                                    synchronized (c3Up.A02) {
                                        c3Up.A00 = true;
                                    }
                                    C39Z c39z = new C39Z(AbstractC10760Rg.A0Z("Never received a response from Google downloading modules: ", C24750yX.A03(c68643Cd)));
                                    if (abstractC677835r2 != null) {
                                        String message = c39z.getMessage();
                                        if (message == null) {
                                            message = StringFormatUtil.formatStrLocaleSafe("Did not received a response from Google downloading modules after %d seconds", (Object) 30);
                                        }
                                        C24750yX.A0F(message);
                                        abstractC677835r2.A0M(c3l3, message, 2, -5);
                                    }
                                    c3i02.A01.A01(c39z);
                                }
                            }
                            if (abstractC677835r2 != null) {
                                abstractC677835r2.A0M(c3l3, "", 1, 0);
                            }
                            C60932pX.A00(c3i02.A01, new C3JS(null, null, 1));
                            synchronized (c60742pC2) {
                                c60742pC2.A04 = false;
                                C60742pC.A02(c60742pC2);
                            }
                        }
                    });
                } catch (Throwable th) {
                }
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r26v0 X.2pC) */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0153 A[Catch: all -> 0x0518, TryCatch #3 {, blocks: (B:328:0x0003, B:330:0x000f, B:333:0x0017, B:347:0x0035, B:348:0x003d, B:350:0x0043, B:352:0x0050, B:353:0x005b, B:345:0x002f, B:346:0x0032, B:336:0x0020, B:354:0x0065, B:356:0x007f, B:357:0x0087, B:374:0x00c7, B:376:0x00cb, B:377:0x00d5, B:379:0x00e0, B:381:0x00e6, B:382:0x00e9, B:384:0x00f0, B:392:0x0110, B:413:0x015e, B:415:0x0165, B:417:0x0173, B:425:0x019d, B:426:0x019e, B:429:0x01a5, B:385:0x00f4, B:387:0x00fa, B:389:0x0100, B:390:0x0103, B:391:0x010d, B:395:0x0115, B:397:0x011f, B:399:0x0125, B:401:0x012b, B:403:0x0132, B:405:0x013a, B:407:0x0147, B:410:0x0153, B:411:0x0156, B:430:0x01a6, B:432:0x01be, B:434:0x01d1, B:566:0x04ed, B:435:0x01e7, B:444:0x0246, B:446:0x024a, B:448:0x024e, B:449:0x0252, B:451:0x0258, B:453:0x0266, B:455:0x0270, B:457:0x0276, B:458:0x0280, B:459:0x0286, B:462:0x029a, B:461:0x0294, B:465:0x02a1, B:467:0x02b6, B:460:0x028d, B:464:0x029c, B:437:0x0214, B:438:0x0220, B:440:0x0226, B:442:0x0233, B:443:0x0237, B:468:0x02cf, B:470:0x02f3, B:471:0x02f6, B:473:0x02fa, B:475:0x0300, B:477:0x0306, B:478:0x0316, B:480:0x031c, B:482:0x0330, B:483:0x0336, B:484:0x033a, B:486:0x0342, B:488:0x034a, B:490:0x0350, B:492:0x0356, B:493:0x035d, B:495:0x0367, B:497:0x0373, B:499:0x0379, B:501:0x037f, B:502:0x0386, B:503:0x0388, B:511:0x03aa, B:519:0x03cc, B:522:0x03d0, B:549:0x0495, B:550:0x049b, B:523:0x03e0, B:525:0x03e7, B:526:0x03ef, B:528:0x03f5, B:530:0x0403, B:531:0x0407, B:533:0x040d, B:534:0x041a, B:535:0x0426, B:537:0x042c, B:539:0x0436, B:540:0x043d, B:542:0x0443, B:545:0x046a, B:547:0x0477, B:543:0x0453, B:544:0x0459, B:548:0x048e, B:552:0x049d, B:555:0x04c0, B:560:0x04d4, B:562:0x04d8, B:565:0x04e0, B:557:0x04c4, B:559:0x04cd, B:567:0x04f2, B:569:0x04f6, B:571:0x04fd, B:358:0x008a, B:360:0x00aa, B:572:0x0507, B:418:0x0174, B:420:0x017c, B:421:0x0186, B:423:0x018c, B:424:0x0199), top: B:584:0x0003, inners: #1, #2, #5, #6, #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void A03(C60742pC c60742pC, C3LD c3ld, boolean z) throws IOException {
        C3I0 c3i0;
        boolean z2;
        String message;
        int i;
        long j;
        long j2;
        AbstractC677835r abstractC677835r;
        C3L3 c3l3;
        Object[] objArr;
        String str;
        Throwable thA0H;
        String str2;
        String message2;
        String strA03;
        synchronized (c60742pC) {
            C37H c37h = (C37H) c3ld;
            if (c37h.A00 == -1 || c37h.A02 == -9) {
                C18960nH.A0O("GooglePlayDownloader", "Error onStateUpdate state info: %s", c3ld.toString());
            } else {
                if (z) {
                    Integer num = C0RG.A00;
                    int i2 = c37h.A01;
                    if (i2 == 2) {
                        num = C0RG.A0Y;
                    } else if (i2 == 5) {
                        num = C0RG.A0C;
                    } else if (i2 == 6 || i2 == 7) {
                        num = C0RG.A0N;
                    }
                    if (num != num) {
                        Iterator it = c3ld.A02().iterator();
                        while (it.hasNext()) {
                            String strA0h = AnonymousClass001.A0h(it);
                            C24750yX.A0F(strA0h);
                            if (AbstractC066707j.A00(strA0h) < 0) {
                                C18960nH.A0G("GooglePlayDownloader", AbstractC10760Rg.A0Z("Unknown module name received from Google sessionState: ", strA0h));
                            }
                            C02C.A06.A00().A01(strA0h, num);
                        }
                    }
                }
                C02B c02b = C02A.A03;
                C02A c02aA00 = c02b.A00();
                Context context = c60742pC.A0B;
                c02aA00.A04(context);
                Map map = c60742pC.A0I;
                int i3 = c37h.A00;
                Integer numValueOf = Integer.valueOf(i3);
                if (map.containsKey(numValueOf)) {
                    c3i0 = (C3I0) map.get(numValueOf);
                    z2 = false;
                } else {
                    C3L3 c3l32 = new C3L3(EnumC60882pR.A03, C18N.A0y(c3ld.A02()));
                    c3i0 = new C3I0(new C60932pX(), c3l32);
                    map.put(numValueOf, c3i0);
                    AbstractC677835r abstractC677835r2 = c60742pC.A0D;
                    if (abstractC677835r2 != null) {
                        abstractC677835r2.A0L(c3l32, c3i0.A02.A00);
                    }
                    z2 = true;
                }
                int i4 = c37h.A01;
                if (i4 == 2) {
                    AbstractC677835r abstractC677835r3 = c60742pC.A0D;
                    if (abstractC677835r3 != null) {
                        C24750yX.A0F(c3i0);
                        if (!c3i0.A00) {
                            abstractC677835r3.A09(c3i0.A02.A00);
                            c3i0.A00 = true;
                        }
                    }
                } else if (i4 == 3) {
                    try {
                        C24750yX.A0C(String.format("Modules: %s downloaded", Arrays.copyOf(new Object[]{A00(c3ld.A02())}, 1)));
                        C24750yX.A0F(c3i0);
                        C3L3 c3l33 = c3i0.A02;
                        AbstractC677835r abstractC677835r4 = c60742pC.A0D;
                        if (abstractC677835r4 != null) {
                            abstractC677835r4.A0I(c3l33);
                        }
                        if (c37h.A01 != 3) {
                            throw AnonymousClass001.A0P("Not in state downloaded");
                        }
                        List<Intent> list = c37h.A08;
                        if (list == null || list.isEmpty()) {
                            C18960nH.A0P("GooglePlayDownloader", "There are no extracted intents for modules %s", A00(c3ld.A02()));
                        } else {
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            c02b.A00().A04(context);
                            Throwable e = null;
                            for (Intent intent : list) {
                                String stringExtra = intent.getStringExtra("module_name");
                                String stringExtra2 = intent.getStringExtra("split_id");
                                if (stringExtra == null) {
                                    objArr = new Object[]{stringExtra2};
                                    str = "Ignoring split with ID %s due to null moduleName";
                                } else if ("heliumiab".equals(stringExtra) || "heliumfulldownload".equals(stringExtra)) {
                                    arrayListA0t.add(stringExtra);
                                } else if (intent.hasExtra("split_id") && !stringExtra.equals(stringExtra2)) {
                                    objArr = new Object[]{stringExtra2};
                                    str = "ignoring split with ID %s";
                                } else {
                                    if (c02b.A00().A01(stringExtra) == null) {
                                        throw C18O.A0P("No hash found for ", stringExtra);
                                    }
                                    if (!AnonymousClass027.A00(c60742pC.A0E, stringExtra).exists() && !C0DU.A01(context, stringExtra)) {
                                        try {
                                            Uri data = intent.getData();
                                            if (data != null) {
                                                C08240Eg c08240Eg = c60742pC.A0F;
                                                synchronized (c08240Eg) {
                                                    C02A c02a = c08240Eg.A01;
                                                    if (!c02a.A04(c08240Eg.A00)) {
                                                        thA0H = AnonymousClass001.A0H("Unable to load module metadata");
                                                    } else if (AbstractC066707j.A00(stringExtra) < 0) {
                                                        C18960nH.A0P("VoltronModuleCache", "Checking cache for %s but module does not exist", stringExtra);
                                                        thA0H = AnonymousClass001.A0H("invalid module found");
                                                    } else if (c02a.A01(stringExtra) != null) {
                                                        c08240Eg.A03.AT0(data, AnonymousClass027.A00(c08240Eg.A02, stringExtra), stringExtra);
                                                    } else {
                                                        thA0H = AnonymousClass001.A0O();
                                                    }
                                                    throw thA0H;
                                                }
                                            }
                                            e = AnonymousClass001.A0H("null uri to extract downloaded file");
                                        } catch (IOException | SecurityException e2) {
                                            e = e2;
                                        }
                                    }
                                    arrayListA0t.add(stringExtra);
                                    C02C.A06.A00().A01(stringExtra, C0RG.A0C);
                                }
                                C18960nH.A0N("GooglePlayDownloader", str, objArr);
                            }
                            if (e != null) {
                                throw new IOException(e);
                            }
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            Iterator itA0z = C18N.A0z(arrayListA0t);
                            while (itA0z.hasNext()) {
                                Object objA0o = C18N.A0o(itA0z);
                                if (!c3ld.A02().contains(objA0o)) {
                                    arrayListA0t2.add(objA0o);
                                }
                            }
                            if (!arrayListA0t2.isEmpty()) {
                                C18960nH.A0P("GooglePlayDownloader", "Extra module extracted from session: %s", A00(arrayListA0t2));
                            }
                            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                            Iterator it2 = c3ld.A02().iterator();
                            while (it2.hasNext()) {
                                Object next = it2.next();
                                if (!arrayListA0t.contains(next)) {
                                    C24750yX.A0F(next);
                                    arrayListA0t3.add(next);
                                }
                            }
                            if (!arrayListA0t3.isEmpty()) {
                                throw new FileNotFoundException(AbstractC10760Rg.A0Z(A00(arrayListA0t3), " were not found in downloaded session"));
                            }
                        }
                        C60932pX.A00(c3i0.A01, new C3JS(null, null, 1));
                        if (abstractC677835r4 != null) {
                            abstractC677835r4.A0N(c3l33, "", 1, c37h.A02, c37h.A03, c37h.A04);
                        }
                    } catch (IOException e3) {
                        C18960nH.A0K("GooglePlayDownloader", "Exception while downloading modules: %s", e3, A00(c3ld.A02()));
                        C24750yX.A0F(c3i0);
                        c3i0.A01.A01(e3);
                        C2pB c2pB = c60742pC.A0L;
                        if (c2pB.A00 || (z2 && c2pB.A01)) {
                            c60742pC.A0G.AE9(i3);
                            AbstractC677835r abstractC677835r5 = c60742pC.A0D;
                            if (abstractC677835r5 != null) {
                                abstractC677835r5.A07(c3i0.A02.A00);
                            }
                        }
                        AbstractC677835r abstractC677835r6 = c60742pC.A0D;
                        if (abstractC677835r6 != null) {
                            message = e3.getMessage();
                            if (message == null) {
                                message = "IOException while downloading modules";
                            }
                            C3L3 c3l34 = c3i0.A02;
                            i = -200;
                            j = c37h.A03;
                            j2 = c37h.A04;
                            abstractC677835r = abstractC677835r6;
                            c3l3 = c3l34;
                        }
                    }
                } else if (i4 == 5) {
                    try {
                        str2 = "GooglePlayDownloader";
                        C24750yX.A0C(String.format("Modules installed: %s. There should be a new context!", Arrays.copyOf(new Object[]{A00(c3ld.A02())}, 1)));
                        Context contextCreatePackageContext = context.createPackageContext(context.getPackageName(), 0);
                        AbstractC19810oj abstractC19810oj = c60742pC.A0M;
                        C24750yX.A0F(contextCreatePackageContext);
                        abstractC19810oj.A00(contextCreatePackageContext);
                    } catch (PackageManager.NameNotFoundException e4) {
                        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                        Iterator it3 = c3ld.A02().iterator();
                        while (it3.hasNext()) {
                            String strA0h2 = AnonymousClass001.A0h(it3);
                            C24750yX.A0F(strA0h2);
                            if (!C0DU.A01(context, strA0h2)) {
                                arrayListA0t4.add(strA0h2);
                            }
                        }
                        str2 = "GooglePlayDownloader";
                        C18960nH.A0M("GooglePlayDownloader", "Unable to refresh context - splits should exist for  %s but not found", e4, arrayListA0t4.toString());
                    }
                    try {
                    } catch (IOException e5) {
                        C18960nH.A0S(str2, e5, "Exception cleaning up module");
                    }
                    if (c37h.A01 != 5) {
                        throw AnonymousClass001.A0P("Expected state to be INSTALLED");
                    }
                    List list2 = c37h.A08;
                    if (list2 != null) {
                        Iterator it4 = list2.iterator();
                        while (it4.hasNext()) {
                            String stringExtra3 = ((Intent) it4.next()).getStringExtra("module_name");
                            if (stringExtra3 == null) {
                                throw AnonymousClass001.A0H("Null module name detected.");
                            }
                            if (c02b.A00().A01(stringExtra3) == null) {
                                throw C18O.A0P("No hash found for ", stringExtra3);
                            }
                            if (C0DU.A01(context, stringExtra3)) {
                                AnonymousClass027.A00(c60742pC.A0E, stringExtra3).delete();
                            } else {
                                C18960nH.A0G(str2, "Attempted to delete download file, but split APK does not exist");
                            }
                        }
                    }
                    C24750yX.A0F(c3i0);
                    C60932pX.A00(c3i0.A01, new C3JS(null, null, 1));
                    c60742pC.A01(i3);
                    AbstractC677835r abstractC677835r7 = c60742pC.A0D;
                    if (abstractC677835r7 != null) {
                        C3L3 c3l35 = c3i0.A02;
                        abstractC677835r7.A0A(c3l35.A00);
                        abstractC677835r7.A0N(c3l35, "", 1, c37h.A02, c37h.A03, c37h.A04);
                    }
                } else if (i4 == 6 || i4 == 7) {
                    C24750yX.A0F(c3i0);
                    C60932pX c60932pX = c3i0.A01;
                    String string = c3ld.toString();
                    int i5 = c37h.A02;
                    C24750yX.A0G(string, 1);
                    C682439d c682439d = new C682439d(string);
                    c682439d.errorCode = i5;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C60932pX.A00(c60932pX, new C3JS(c682439d, Integer.valueOf(i5), 2));
                    c60742pC.A01(i3);
                    abstractC677835r = c60742pC.A0D;
                    if (abstractC677835r != null) {
                        C3L3 c3l36 = c3i0.A02;
                        abstractC677835r.A08(c3l36.A00);
                        message = c3ld.toString();
                        i = i5;
                        j = c37h.A03;
                        j2 = c37h.A04;
                        c3l3 = c3l36;
                        abstractC677835r.A0N(c3l3, message, 2, i, j, j2);
                    }
                } else if (i4 == 8) {
                    AbstractC677835r abstractC677835r8 = c60742pC.A0D;
                    if (abstractC677835r8 != null) {
                        C24750yX.A0F(c3i0);
                        abstractC677835r8.A0C(c3i0.A02.A00);
                    }
                    C24750yX.A0F(c3i0);
                    C3L3 c3l37 = c3i0.A02;
                    if (c3l37.A01 != EnumC60882pR.A04) {
                        int i6 = c3l37.A00;
                        if (abstractC677835r8 != null) {
                            abstractC677835r8.A0F(i6, "Not foreground use case");
                        }
                        c60742pC.A0G.AE9(i3);
                        if (abstractC677835r8 != null) {
                            abstractC677835r8.A07(i6);
                        }
                    } else {
                        Activity activityA00 = C1To.A00();
                        if (activityA00 == null) {
                            int i7 = c3l37.A00;
                            if (abstractC677835r8 != null) {
                                abstractC677835r8.A0F(i7, "Unable to get current activity.");
                            }
                            c3i0.A01.A01(new Exception("Unable to get current activity."));
                        } else {
                            try {
                                if (!c60742pC.A0G.DBx(activityA00, c3ld)) {
                                    int i8 = c3l37.A00;
                                    if (abstractC677835r8 != null) {
                                        abstractC677835r8.A0F(i8, "Confirmation dialog not started.");
                                    }
                                } else if (abstractC677835r8 != null) {
                                    abstractC677835r8.A0B(c3l37.A00);
                                }
                            } catch (IntentSender.SendIntentException e6) {
                                int i9 = c3l37.A00;
                                if (e6.getMessage() != null) {
                                    String message3 = e6.getMessage();
                                    C24750yX.A0F(message3);
                                    if (message3.length() != 0) {
                                        message2 = e6.getMessage();
                                        C24750yX.A0F(message2);
                                    }
                                    if (abstractC677835r8 != null) {
                                        abstractC677835r8.A0F(i9, message2);
                                    }
                                    c3i0.A01.A01(e6);
                                }
                                message2 = "SendIntentException";
                                if (abstractC677835r8 != null) {
                                }
                                c3i0.A01.A01(e6);
                            }
                        }
                        c60742pC.A01(i3);
                    }
                    if (c60742pC.A09 && abstractC677835r8 != null) {
                        int i10 = c3l37.A00;
                        C60372oZ c60372oZ = c60742pC.A08;
                        String strA00 = c60372oZ != null ? AbstractC863840k.A00("\n", c60372oZ.A00.A03()) : null;
                        synchronized (C60402oc.class) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            C60412od c60412od = C60402oc.A00;
                            if (c60412od != null) {
                                Iterator it5 = c60412od.A00.A03().iterator();
                                while (it5.hasNext()) {
                                    sbA0k.append(AnonymousClass001.A0h(it5));
                                    sbA0k.append("\n");
                                }
                            }
                            strA03 = C24750yX.A03(sbA0k);
                        }
                        abstractC677835r8.A0G(i10, strA00, strA03);
                    }
                }
            }
        }
    }

    public C60742pC() {
    }
}
