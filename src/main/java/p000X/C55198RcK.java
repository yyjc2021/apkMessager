package p000X;

import android.os.Process;
import com.facebook.fury.context.ReqContext;
import com.facebook.systrace.Systrace;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;

/* renamed from: X.RcK */
/* loaded from: classes10.dex */
public final class C55198RcK extends Thread {
    public static final String __redex_internal_original_name = "SimpleWorker";
    public int A00;
    public int A01;
    public C53707QYn A02;
    public String A03;
    public List A04;
    public AtomicInteger A05;
    public boolean A06;
    public boolean A07;
    public volatile OGO A08;

    private final void A00() {
        ReqContext reqContextA01;
        C53707QYn c53707QYn = this.A02;
        int i = this.A01;
        int[] iArr = c53707QYn.A06;
        List list = c53707QYn.A04;
        List list2 = c53707QYn.A03;
        AtomicInteger atomicInteger = c53707QYn.A05;
        OGO ogoA00 = C53707QYn.A00(c53707QYn, list, list2, atomicInteger, iArr, i);
        if (ogoA00 != null) {
            this.A08 = new MEO(ogoA00);
        } else {
            atomicInteger.decrementAndGet();
            ((AbstractCollection) list2.get(i - 1)).add(this);
            do {
                LockSupport.park();
            } while (this.A08 == null);
        }
        OGO ogo = this.A08;
        if (ogo != null) {
            List list3 = this.A04;
            if (!list3.isEmpty()) {
                c53707QYn.A01();
                Iterator it = list3.iterator();
                if (it.hasNext()) {
                    it.next();
                    throw AnonymousClass001.A0R("onStartTask");
                }
            }
            ReqContext reqContext = ogo.A04;
            if (reqContext != null) {
                reqContextA01 = C03H.A01(reqContext, reqContext.getTag(), reqContext.getType());
            } else {
                reqContextA01 = null;
            }
            try {
                ogo.run();
                if (reqContextA01 != null) {
                    reqContextA01.close();
                }
            } catch (Throwable th) {
                if (reqContextA01 != null) {
                    try {
                        C03H.A05(reqContextA01, th);
                    } finally {
                    }
                }
                if (this.A06) {
                    throw th;
                }
                if (reqContextA01 != null) {
                    reqContextA01.close();
                }
            }
            if (!list3.isEmpty()) {
                c53707QYn.A01();
                Iterator it2 = list3.iterator();
                if (it2.hasNext()) {
                    it2.next();
                    throw AnonymousClass001.A0R("onFinishTask");
                }
            }
        }
        this.A08 = null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws IllegalArgumentException {
        int i = this.A00;
        int threadPriority = Process.getThreadPriority(Process.myTid());
        if (Systrace.A0F(1L)) {
            AbstractC19600oL.A01(AbstractC10760Rg.A0C(threadPriority, i, "ScopedPriorityChange from priority=", " to priority="));
        }
        AbstractC13400bm.A00(i, 1210006799);
        while (!this.A07) {
            try {
                int i2 = this.A05.get();
                if (i2 != i) {
                    int threadPriority2 = Process.getThreadPriority(Process.myTid());
                    if (Systrace.A0F(1L)) {
                        AbstractC19600oL.A01(AbstractC10760Rg.A0C(threadPriority2, i2, "ScopedPriorityChange from priority=", " to priority="));
                    }
                    AbstractC13400bm.A00(i2, -1348815326);
                    try {
                        A00();
                        AbstractC13400bm.A00(threadPriority2, -1085053026);
                        AbstractC36438HSt.A12();
                    } catch (Throwable th) {
                        AbstractC13400bm.A00(threadPriority2, 1668077384);
                        AbstractC36438HSt.A12();
                        throw th;
                    }
                } else {
                    A00();
                }
            } catch (Throwable th2) {
                AbstractC13400bm.A00(threadPriority, -1106046605);
                AbstractC36438HSt.A12();
                throw th2;
            }
        }
        AbstractC13400bm.A00(threadPriority, 1010534301);
        if (Systrace.A0F(1L)) {
            AbstractC19600oL.A00();
        }
    }
}
