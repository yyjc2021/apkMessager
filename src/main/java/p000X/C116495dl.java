package p000X;

import android.os.SystemClock;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.5dl */
/* loaded from: classes4.dex */
public final class C116495dl {
    public ScheduledExecutorService A01;
    public final C116485dk A02;
    public final LinkedList A05 = new LinkedList();
    public final HashSet A04 = new HashSet();
    public final Object A03 = new Object();
    public int A00 = 0;
    public final AtomicInteger A06 = new AtomicInteger(0);

    public C116495dl(C116485dk c116485dk, ScheduledExecutorService scheduledExecutorService) {
        this.A02 = c116485dk;
        this.A01 = scheduledExecutorService;
        if (scheduledExecutorService != null) {
            C115445br c115445br = c116485dk.A00.A0C.gen;
            if (c115445br.enable_expired_prefetch_tasks_cleanup) {
                long j = c115445br.expired_prefetch_task_cleanup_interval_ms;
                if (j > 0) {
                    scheduledExecutorService.scheduleWithFixedDelay(new Runnable() { // from class: X.RM5
                        public static final String __redex_internal_original_name = "TaskQueueExecutor$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C116495dl c116495dl = this.A00;
                            C115445br c115445br2 = c116495dl.A02.A00.A0C.gen;
                            if (c115445br2.enable_expired_prefetch_tasks_cleanup) {
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                long j2 = c115445br2.prefetch_task_ttl_ms;
                                LinkedList linkedListA11 = C18N.A11();
                                LinkedList linkedList = c116495dl.A05;
                                synchronized (linkedList) {
                                    Iterator it = linkedList.iterator();
                                    while (it.hasNext()) {
                                        C52856Pub c52856Pub = (C52856Pub) it.next();
                                        if (c52856Pub != null && jElapsedRealtime - c52856Pub.A00 > j2) {
                                            linkedListA11.add(c52856Pub);
                                            it.remove();
                                        }
                                    }
                                }
                                Iterator it2 = linkedListA11.iterator();
                                while (it2.hasNext()) {
                                    InterfaceC55991Rts interfaceC55991Rts = ((C52856Pub) it2.next()).A01;
                                    if (interfaceC55991Rts != null) {
                                        interfaceC55991Rts.CPB(AbstractC50917Ogz.A00(C0RG.A03));
                                    }
                                }
                                if (linkedListA11.isEmpty()) {
                                    return;
                                }
                                AbstractC103564sq.A02("TaskQueueExecutor", "Cleaned up %d expired tasks (TTL: %dms)", AbstractC50863Ofy.A1Z(Integer.valueOf(linkedListA11.size()), j2));
                            }
                        }
                    }, j, j, TimeUnit.MILLISECONDS);
                }
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:207:0x017d
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static void A00(p000X.C52856Pub r10, p000X.C116495dl r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C116495dl.A00(X.Pub, X.5dl, boolean):void");
    }

    public static void A01(Object obj) {
        if (obj != null) {
            AbstractC103564sq.A02("TaskQueueExecutor", "%s", obj);
        }
    }

    private void A02(String str, long j) {
        if (j <= 0 || j > 100) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = this.A05;
        synchronized (linkedList2) {
            int size = linkedList2.size();
            int iFloor = (int) Math.floor((j / 100.0d) * size);
            if (iFloor <= 0) {
                return;
            }
            EnumC139476fx[] enumC139476fxArr = {EnumC139476fx.NONE, EnumC139476fx.LOW, EnumC139476fx.HIGH, EnumC139476fx.URGENT};
            int i = 0;
            int i2 = 0;
            do {
                EnumC139476fx enumC139476fx = enumC139476fxArr[i];
                if (i2 >= iFloor) {
                    break;
                }
                Iterator it = linkedList2.iterator();
                while (it.hasNext() && i2 < iFloor) {
                    C52856Pub c52856Pub = (C52856Pub) it.next();
                    if (c52856Pub != null && c52856Pub.A01.B7Y() == enumC139476fx) {
                        linkedList.add(c52856Pub);
                        it.remove();
                        i2++;
                    }
                }
                i++;
            } while (i < 4);
            Iterator it2 = linkedList.iterator();
            while (it2.hasNext()) {
                InterfaceC55991Rts interfaceC55991Rts = ((C52856Pub) it2.next()).A01;
                if (interfaceC55991Rts != null) {
                    interfaceC55991Rts.CPB(str);
                }
            }
            if (!linkedList.isEmpty()) {
                AbstractC103564sq.A02("TaskQueueExecutor", "Removed %d tasks (%d%% of %d total tasks) by percentage cleanup", C18O.A1a(Integer.valueOf(linkedList.size()), Long.valueOf(j), size));
            }
            linkedList.size();
        }
    }

    public LinkedList A03(Object obj, String str) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = this.A05;
        synchronized (linkedList2) {
            ListIterator listIterator = linkedList2.listIterator();
            while (listIterator.hasNext()) {
                C52856Pub c52856Pub = (C52856Pub) listIterator.next();
                AnonymousClass066.A00(c52856Pub);
                if (obj.equals(c52856Pub.A01)) {
                    InterfaceC55991Rts interfaceC55991Rts = c52856Pub.A01;
                    if (interfaceC55991Rts != null) {
                        interfaceC55991Rts.CPB(str);
                    }
                    linkedList.add(interfaceC55991Rts);
                    listIterator.remove();
                }
            }
        }
        return linkedList;
    }

    public void A04(InterfaceC55991Rts interfaceC55991Rts, int i, boolean z) {
        C52856Pub c52856Pub = new C52856Pub();
        c52856Pub.A01 = interfaceC55991Rts;
        c52856Pub.A02 = new AtomicInteger(i);
        c52856Pub.A00 = SystemClock.elapsedRealtime();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00(c52856Pub, this, z);
    }
}
