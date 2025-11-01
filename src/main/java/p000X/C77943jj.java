package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.facebook.common.stringformat.StringFormatUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.3jj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C77943jj {
    public final int A00;
    public final int A01;
    public final HandlerThread A02;
    public final C4B4 A03;
    public final ConcurrentHashMap A04 = new ConcurrentHashMap(20, 0.9f, 1);
    public final AtomicBoolean A05;
    public volatile Handler A06;

    public C77943jj(C4B4 c4b4, int i, int i2) {
        HandlerThread handlerThread = new HandlerThread("HungTaskTracker", 19);
        AbstractC11190Tg.A00(handlerThread);
        this.A02 = handlerThread;
        this.A05 = new AtomicBoolean();
        this.A03 = c4b4;
        this.A01 = i;
        this.A00 = i2;
        if (i > 0 || i2 > 0) {
            if (this.A06 == null) {
                synchronized (this) {
                    if (this.A06 == null) {
                        HandlerThread handlerThread2 = this.A02;
                        handlerThread2.start();
                        final Looper looper = handlerThread2.getLooper();
                        this.A06 = new Handler(looper) { // from class: X.3o2
                            @Override // android.os.Handler
                            public void handleMessage(Message message) {
                                long j;
                                int i3 = message.what;
                                if (i3 == 1) {
                                    C77943jj c77943jj = this;
                                    long jUptimeMillis = SystemClock.uptimeMillis();
                                    ConcurrentHashMap concurrentHashMap = c77943jj.A04;
                                    Iterator itA10 = AnonymousClass001.A10(concurrentHashMap);
                                    ArrayList arrayListA0q = null;
                                    while (itA10.hasNext()) {
                                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                        if (AnonymousClass001.A07(entryA13.getValue()) + c77943jj.A01 <= jUptimeMillis) {
                                            arrayListA0q = C18O.A0q(arrayListA0q);
                                            String strCtG = ((InterfaceC881748x) entryA13.getKey()).CtG();
                                            arrayListA0q.add(Pair.create(StringFormatUtil.formatStrLocaleSafe("Hung Task Detected - %s", strCtG), StringFormatUtil.formatStrLocaleSafe("Task took longer then %dS: %s", Long.valueOf((jUptimeMillis - AnonymousClass001.A07(entryA13.getValue())) / 1000), strCtG)));
                                            itA10.remove();
                                        }
                                    }
                                    if (arrayListA0q != null) {
                                        Iterator it = arrayListA0q.iterator();
                                        while (it.hasNext()) {
                                            Pair pair = (Pair) it.next();
                                            C117015ee.A00((String) pair.first, (String) pair.second, null);
                                        }
                                    }
                                    C0OO.A01(c77943jj.A06, "We only enter this method if we've created the handler");
                                    Iterator it2 = concurrentHashMap.values().iterator();
                                    long jMin = Long.MAX_VALUE;
                                    while (it2.hasNext()) {
                                        jMin = Math.min(jMin, AnonymousClass001.A07(it2.next()));
                                    }
                                    if (jMin != Long.MAX_VALUE) {
                                        c77943jj.A06.sendEmptyMessageAtTime(1, jMin + c77943jj.A01);
                                        return;
                                    } else {
                                        c77943jj.A05.set(false);
                                        return;
                                    }
                                }
                                if (i3 != 2) {
                                    super.handleMessage(message);
                                    return;
                                }
                                C77943jj c77943jj2 = this;
                                BlockingQueueC274319i blockingQueueC274319i = ((C275019s) c77943jj2.A03).A01;
                                C274819n c274819n = blockingQueueC274319i.A06;
                                c274819n.A00();
                                try {
                                    C19e c19e = blockingQueueC274319i.A07;
                                    Iterator it3 = c19e.A04.iterator();
                                    C1AQ c1aq = null;
                                    while (it3.hasNext()) {
                                        C1AQ c1aq2 = (C1AQ) it3.next();
                                        if (c1aq == null || (c1aq2 != null && c1aq2.BBs() < c1aq.BBs())) {
                                            c1aq = c1aq2;
                                        }
                                    }
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    c19e.A0A(arrayListA0t);
                                    Iterator it4 = arrayListA0t.iterator();
                                    while (it4.hasNext()) {
                                        PriorityQueue priorityQueue = ((C275519z) it4.next()).A01;
                                        C1AQ c1aq3 = null;
                                        if (priorityQueue != null) {
                                            Iterator it5 = priorityQueue.iterator();
                                            while (it5.hasNext()) {
                                                C1AQ c1aq4 = (C1AQ) it5.next();
                                                if (c1aq3 == null || (c1aq4 != null && c1aq4.BBs() < c1aq3.BBs())) {
                                                    c1aq3 = c1aq4;
                                                }
                                            }
                                        }
                                        if (c1aq == null || (c1aq3 != null && c1aq3.BBs() < c1aq.BBs())) {
                                            c1aq = c1aq3;
                                        }
                                    }
                                    if (c1aq != null) {
                                        long jNanoTime = (System.nanoTime() - c1aq.BBs()) / 1000000;
                                        if (jNanoTime >= c77943jj2.A00) {
                                            String strCtG2 = c1aq.CtG();
                                            EnumC275319x enumC275319xCiw = c1aq.Ciw();
                                            String str = c1aq.ASg().A0A;
                                            Character chValueOf = Character.valueOf(enumC275319xCiw.mToken);
                                            Long lValueOf = Long.valueOf(jNanoTime);
                                            StringBuilder sbA0k = AnonymousClass001.A0k();
                                            Iterator itA102 = AnonymousClass001.A10(c77943jj2.A04);
                                            while (itA102.hasNext()) {
                                                Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                                                if (entryA132.getKey() == null || ((C1AQ) entryA132.getKey()).AGu() == null) {
                                                    j = -1;
                                                } else {
                                                    C78033js c78033jsAGu = ((C1AQ) entryA132.getKey()).AGu();
                                                    j = c78033jsAGu.A01 - c78033jsAGu.A08;
                                                }
                                                sbA0k.append(((InterfaceC881748x) entryA132.getKey()).CtG());
                                                sbA0k.append("(executingFor=");
                                                sbA0k.append((System.nanoTime() - AnonymousClass001.A07(entryA132.getValue())) / 1000000);
                                                sbA0k.append(", queuedFor=");
                                                if (j > 0) {
                                                    j /= 1000000;
                                                }
                                                sbA0k.append(j);
                                                sbA0k.append("ms), ");
                                            }
                                            C117015ee.A00("Queue Hung Detected", StringFormatUtil.formatStrLocaleSafe("queue: %s head: %s priority: %s waitTimeMs: %dms runningTasks: %s", str, strCtG2, chValueOf, lValueOf, sbA0k.toString()), null);
                                            return;
                                        }
                                    }
                                    C0OO.A01(c77943jj2.A06, "We only enter this method if we've created the handler");
                                    c77943jj2.A06.sendEmptyMessageDelayed(2, c77943jj2.A00);
                                } finally {
                                    c274819n.A02();
                                }
                            }
                        };
                    }
                }
            }
            if (i2 > 0) {
                C0OO.A01(this.A06, "We only enter this method if we've created the handler");
                this.A06.sendEmptyMessageDelayed(2, this.A00);
            }
        }
    }
}
