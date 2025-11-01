package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import com.facebook.fury.context.ReqContext;
import com.facebook.systrace.Systrace;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Qmn */
/* loaded from: classes10.dex */
public final class C54039Qmn {
    public static final String[] A0M = {"Created", "Started", "Initialized", "Loaded"};
    public int A00;
    public int A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final MessageQueue.IdleHandler A06;
    public final C55012RWy A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final Runnable A0D;
    public final Map A0E;
    public final Set A0F;
    public final Semaphore A0G;
    public final AtomicBoolean A0H;
    public final AtomicInteger A0I;
    public final int A0J;
    public volatile MessageQueue A0K;
    public volatile boolean A0L;

    public C54039Qmn() {
        int iHashCode = hashCode();
        this.A0J = iHashCode;
        this.A0K = null;
        this.A02 = false;
        this.A07 = new C55012RWy();
        this.A0E = new HashMap(8);
        this.A0I = AbstractC50863Ofy.A18(0);
        this.A0F = AnonymousClass001.A0x();
        this.A03 = false;
        this.A0L = false;
        this.A0H = AbstractC36435HSq.A1K(false);
        this.A0B = C271818c.A00(65751);
        this.A08 = C271818c.A00(65725);
        this.A09 = C271818c.A00(16833);
        this.A0C = C271918d.A00(16396);
        this.A0A = C271918d.A00(148492);
        this.A06 = new C51719Oyo(this);
        this.A0D = new Runnable() { // from class: X.RM3
            public static final String __redex_internal_original_name = "LightweightAppChoreographerImpl$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C54039Qmn c54039Qmn = this.A00;
                if (c54039Qmn.A0K == null) {
                    c54039Qmn.A0K = Looper.myQueue();
                }
                if (c54039Qmn.A03) {
                    return;
                }
                c54039Qmn.A03 = true;
                c54039Qmn.A0K.addIdleHandler(c54039Qmn.A06);
            }
        };
        C02P c02p = (C02P) C272118f.A01(131141);
        Systrace.A03(8L, "LWAppChoreoHandler", iHashCode);
        Systrace.A0B("LWAppChoreoHandler", iHashCode, A0M[0]);
        C27901Bl.A00(c02p);
        int iMax = Math.max(1, Runtime.getRuntime().availableProcessors() - 1);
        this.A0G = iMax != 0 ? new Semaphore(iMax, false) : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A00() {
        RWX rwx;
        int i;
        if (this.A00 <= 0) {
            Iterator itA12 = AnonymousClass001.A12(this.A0E);
            RWX rwx2 = null;
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                RWX rwx3 = (RWX) ((PriorityQueue) entryA13.getValue()).peek();
                if (!this.A0F.contains(entryA13.getKey()) && rwx3 != null && !rwx3.A08 && (i = this.A01) != 0 && i != 1 && i != 2 && A02() && (rwx2 == null || C55012RWy.A00(rwx3, rwx2) < 0)) {
                    rwx2 = rwx3;
                }
            }
            if (rwx2 != null) {
                Semaphore semaphore = this.A0G;
                if (semaphore == null || semaphore.tryAcquire()) {
                    this.A0F.add(rwx2.A07);
                    this.A00++;
                    A01(rwx2);
                    ReqContext reqContext = rwx2.A04;
                    if (reqContext == null || C0w1.A00() == C0w0.NONE) {
                        rwx = rwx2;
                    } else {
                        C0H1 c0h1 = new C0H1(rwx2);
                        c0h1.A00 = reqContext;
                        rwx = c0h1;
                    }
                    rwx2.A07.execute(rwx);
                }
            }
        }
    }

    private void A01(RWX rwx) {
        Map map = this.A0E;
        ExecutorService executorService = rwx.A07;
        PriorityQueue priorityQueue = (PriorityQueue) map.get(executorService);
        Preconditions.checkNotNull(priorityQueue);
        Preconditions.checkState(C18O.A1W(rwx, priorityQueue.poll()));
        if (priorityQueue.isEmpty()) {
            map.remove(executorService);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        if (this.A01 < 3 || this.A04 || this.A05) {
            return false;
        }
        if (!this.A0L) {
            if (!((C57832iR) this.A09.get()).A01) {
                boolean z = C18P.A0E(this.A0B) - AbstractC93734aB.A0O(this.A08).A0Y >= 60000;
                this.A0L = z;
            }
        }
        return this.A0L || !AbstractC93734aB.A0O(this.A08).A0J();
    }

    public static boolean A03(MessageQueue messageQueue) {
        return messageQueue.isIdle();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0199 A[Catch: all -> 0x01d1, TryCatch #0 {all -> 0x01d1, blocks: (B:111:0x0000, B:179:0x0180, B:182:0x0186, B:183:0x0189, B:187:0x0191, B:189:0x0199, B:191:0x01a3, B:194:0x01a8, B:196:0x01ac, B:198:0x01b4, B:199:0x01be, B:115:0x0011, B:118:0x0019, B:119:0x0023, B:120:0x0029, B:121:0x0031, B:123:0x0044, B:124:0x004f, B:125:0x0053, B:126:0x005b, B:127:0x0063, B:129:0x006c, B:130:0x0074, B:131:0x0075, B:133:0x0088, B:134:0x008b, B:137:0x009e, B:139:0x00b1, B:140:0x00b4, B:143:0x00c1, B:145:0x00c9, B:146:0x00d0, B:148:0x00d6, B:151:0x00f4, B:154:0x00fa, B:158:0x0104, B:160:0x0108, B:163:0x0110, B:165:0x0132, B:167:0x013a, B:168:0x0141, B:172:0x0153, B:175:0x015a, B:177:0x016d, B:178:0x0178), top: B:205:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x01a3 A[Catch: all -> 0x01d1, TryCatch #0 {all -> 0x01d1, blocks: (B:111:0x0000, B:179:0x0180, B:182:0x0186, B:183:0x0189, B:187:0x0191, B:189:0x0199, B:191:0x01a3, B:194:0x01a8, B:196:0x01ac, B:198:0x01b4, B:199:0x01be, B:115:0x0011, B:118:0x0019, B:119:0x0023, B:120:0x0029, B:121:0x0031, B:123:0x0044, B:124:0x004f, B:125:0x0053, B:126:0x005b, B:127:0x0063, B:129:0x006c, B:130:0x0074, B:131:0x0075, B:133:0x0088, B:134:0x008b, B:137:0x009e, B:139:0x00b1, B:140:0x00b4, B:143:0x00c1, B:145:0x00c9, B:146:0x00d0, B:148:0x00d6, B:151:0x00f4, B:154:0x00fa, B:158:0x0104, B:160:0x0108, B:163:0x0110, B:165:0x0132, B:167:0x013a, B:168:0x0141, B:172:0x0153, B:175:0x015a, B:177:0x016d, B:178:0x0178), top: B:205:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x01a8 A[Catch: all -> 0x01d1, TryCatch #0 {all -> 0x01d1, blocks: (B:111:0x0000, B:179:0x0180, B:182:0x0186, B:183:0x0189, B:187:0x0191, B:189:0x0199, B:191:0x01a3, B:194:0x01a8, B:196:0x01ac, B:198:0x01b4, B:199:0x01be, B:115:0x0011, B:118:0x0019, B:119:0x0023, B:120:0x0029, B:121:0x0031, B:123:0x0044, B:124:0x004f, B:125:0x0053, B:126:0x005b, B:127:0x0063, B:129:0x006c, B:130:0x0074, B:131:0x0075, B:133:0x0088, B:134:0x008b, B:137:0x009e, B:139:0x00b1, B:140:0x00b4, B:143:0x00c1, B:145:0x00c9, B:146:0x00d0, B:148:0x00d6, B:151:0x00f4, B:154:0x00fa, B:158:0x0104, B:160:0x0108, B:163:0x0110, B:165:0x0132, B:167:0x013a, B:168:0x0141, B:172:0x0153, B:175:0x015a, B:177:0x016d, B:178:0x0178), top: B:205:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x01be A[Catch: all -> 0x01d1, TRY_LEAVE, TryCatch #0 {all -> 0x01d1, blocks: (B:111:0x0000, B:179:0x0180, B:182:0x0186, B:183:0x0189, B:187:0x0191, B:189:0x0199, B:191:0x01a3, B:194:0x01a8, B:196:0x01ac, B:198:0x01b4, B:199:0x01be, B:115:0x0011, B:118:0x0019, B:119:0x0023, B:120:0x0029, B:121:0x0031, B:123:0x0044, B:124:0x004f, B:125:0x0053, B:126:0x005b, B:127:0x0063, B:129:0x006c, B:130:0x0074, B:131:0x0075, B:133:0x0088, B:134:0x008b, B:137:0x009e, B:139:0x00b1, B:140:0x00b4, B:143:0x00c1, B:145:0x00c9, B:146:0x00d0, B:148:0x00d6, B:151:0x00f4, B:154:0x00fa, B:158:0x0104, B:160:0x0108, B:163:0x0110, B:165:0x0132, B:167:0x013a, B:168:0x0141, B:172:0x0153, B:175:0x015a, B:177:0x016d, B:178:0x0178), top: B:205:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A04(Message message) {
        Semaphore semaphore;
        RWX rwx;
        try {
            boolean z = false;
            boolean z2 = true;
            switch (message.what) {
                case 0:
                    int i = message.arg1;
                    this.A01 = i;
                    if (i != 3) {
                        Systrace.A0B("LWAppChoreoHandler", this.A0J, A0M[i]);
                    } else {
                        Systrace.A05(8L, "LWAppChoreoHandler", this.A0J);
                    }
                    z = true;
                    z2 = false;
                    if (this.A01 != 0) {
                        if (z) {
                            A00();
                        }
                        if (this.A01 >= 3 && ((z2 || z) && this.A0I.get() > 0)) {
                            if (this.A0H.compareAndSet(true, false) || !this.A02) {
                                if (this.A0K == null && A03(this.A0K)) {
                                    Message messageObtain = Message.obtain();
                                    messageObtain.what = 1;
                                    A04(messageObtain);
                                } else {
                                    this.A02 = true;
                                    ((Handler) this.A0C.get()).post(this.A0D);
                                }
                            }
                        }
                    }
                    return;
                case 1:
                    this.A02 = false;
                    if (A02()) {
                        Iterator itA12 = AnonymousClass001.A12(this.A0E);
                        RWX rwx2 = null;
                        while (itA12.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                            RWX rwx3 = (RWX) ((PriorityQueue) entryA13.getValue()).peek();
                            if (!this.A0F.contains(entryA13.getKey()) && rwx3 != null && rwx3.A08 && (rwx2 == null || C55012RWy.A00(rwx3, rwx2) < 0)) {
                                rwx2 = rwx3;
                            }
                        }
                        if (rwx2 != null && ((semaphore = this.A0G) == null || semaphore.tryAcquire())) {
                            this.A0F.add(rwx2.A07);
                            int iDecrementAndGet = this.A0I.decrementAndGet();
                            C02M.A05(AbstractC10760Rg.A0Z("idleTask:", rwx2.A06), 2053215286);
                            A01(rwx2);
                            ReqContext reqContext = rwx2.A04;
                            if (reqContext == null || C0w1.A00() == C0w0.NONE) {
                                rwx = rwx2;
                            } else {
                                C0H1 c0h1 = new C0H1(rwx2);
                                c0h1.A00 = reqContext;
                                rwx = c0h1;
                            }
                            rwx2.A07.execute(rwx);
                            C02M.A00(1591152805);
                            if (iDecrementAndGet > 0 && (semaphore == null || semaphore.availablePermits() > 0)) {
                            }
                        }
                    }
                    return;
                case 2:
                    RWX rwx4 = (RWX) message.obj;
                    Preconditions.checkNotNull(rwx4);
                    Map map = this.A0E;
                    ExecutorService executorService = rwx4.A07;
                    PriorityQueue priorityQueue = (PriorityQueue) map.get(executorService);
                    if (priorityQueue == null) {
                        priorityQueue = new PriorityQueue(4, this.A07);
                        map.put(executorService, priorityQueue);
                    }
                    priorityQueue.add(rwx4);
                    z = true;
                    z2 = false;
                    if (this.A01 != 0) {
                    }
                    return;
                case 3:
                    RWX rwx5 = (RWX) message.obj;
                    Preconditions.checkNotNull(rwx5);
                    Map map2 = this.A0E;
                    ExecutorService executorService2 = rwx5.A07;
                    PriorityQueue priorityQueue2 = (PriorityQueue) map2.get(executorService2);
                    if (priorityQueue2 == null) {
                        priorityQueue2 = new PriorityQueue(4, this.A07);
                        map2.put(executorService2, priorityQueue2);
                    }
                    priorityQueue2.add(rwx5);
                    this.A0I.incrementAndGet();
                    if (this.A01 != 0) {
                    }
                    return;
                case 4:
                    this.A04 = false;
                    Systrace.A05(8L, "LWAppChoreoHandler/UIBusy", this.A0J);
                    z = true;
                    z2 = false;
                    if (this.A01 != 0) {
                    }
                    return;
                case 5:
                    this.A04 = true;
                    Systrace.A03(8L, "LWAppChoreoHandler/UIBusy", this.A0J);
                    z2 = false;
                    if (this.A01 != 0) {
                    }
                    return;
                case 6:
                    this.A05 = false;
                    Systrace.A05(8L, "LWAppChoreoHandler/UserBusy", this.A0J);
                    z = true;
                    z2 = false;
                    if (this.A01 != 0) {
                    }
                    return;
                case 7:
                    this.A05 = true;
                    Systrace.A03(8L, "LWAppChoreoHandler/UserBusy", this.A0J);
                    z2 = false;
                    if (this.A01 != 0) {
                    }
                    return;
                case 8:
                    Preconditions.checkState(this.A0F.remove((ExecutorService) message.obj), "Executor wasn't set");
                    Semaphore semaphore2 = this.A0G;
                    if (semaphore2 != null) {
                        semaphore2.release();
                    }
                    this.A00--;
                    A00();
                    if (this.A0I.get() > 0) {
                        if (this.A0H.compareAndSet(true, false)) {
                            if (this.A0K == null) {
                                this.A02 = true;
                                ((Handler) this.A0C.get()).post(this.A0D);
                                break;
                            }
                            break;
                        }
                    }
                    return;
                case 9:
                    Preconditions.checkState(this.A0F.remove((ExecutorService) message.obj), "Executor wasn't set");
                    Semaphore semaphore3 = this.A0G;
                    if (semaphore3 != null) {
                        semaphore3.release();
                    }
                    A00();
                    if (this.A0I.get() > 0) {
                        if (this.A0H.compareAndSet(true, false)) {
                        }
                    }
                    return;
                case 10:
                    Preconditions.checkNotNull(null);
                    throw C0RU.createAndThrow();
                default:
                    z2 = false;
                    if (this.A01 != 0) {
                    }
                    return;
            }
        } finally {
            message.recycle();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x006e, code lost:
    
        if (((p000X.RWX) r0).A05.intValue() < 0) goto L135;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0017 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(Message message) {
        boolean z;
        QX9 qx9 = (QX9) this.A0A.get();
        int i = message.what;
        if (i != 0) {
            if (i != 2) {
                switch (i) {
                    case 4:
                        synchronized (qx9.A02) {
                            qx9.A00 = false;
                        }
                        while (true) {
                            synchronized (qx9.A02) {
                                if (!qx9.A01) {
                                    z = qx9.A00;
                                }
                            }
                            if (z) {
                                if (message != null) {
                                    if (message.what != 1) {
                                        qx9.A05.add(message);
                                        return;
                                    }
                                    C54039Qmn c54039Qmn = qx9.A06;
                                    AnonymousClass066.A00(c54039Qmn);
                                    c54039Qmn.A0H.set(true);
                                    return;
                                }
                                return;
                            }
                            Message message2 = (Message) qx9.A05.poll();
                            if (message2 != null) {
                                QX9.A00(message2, qx9);
                            } else {
                                if (message == null) {
                                    return;
                                }
                                QX9.A00(message, qx9);
                                message = null;
                            }
                        }
                    case 5:
                        synchronized (qx9.A02) {
                            qx9.A00 = true;
                        }
                        break;
                    case 6:
                        synchronized (qx9.A02) {
                            qx9.A01 = false;
                        }
                        while (true) {
                            synchronized (qx9.A02) {
                            }
                        }
                        break;
                    case 7:
                        synchronized (qx9.A02) {
                            qx9.A01 = true;
                        }
                        break;
                    case 8:
                    case 9:
                    case 10:
                        break;
                    default:
                        while (true) {
                            synchronized (qx9.A02) {
                            }
                        }
                        break;
                }
            } else {
                Object obj = message.obj;
                AnonymousClass066.A00(obj);
            }
        }
        QX9.A00(message, qx9);
    }
}
