package p000X;

import android.util.SparseBooleanArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.1IT */
/* loaded from: classes2.dex */
public final class C1IT implements AnonymousClass491 {
    public final C273418w A02 = C273518x.A00(16494);
    public final C273418w A01 = C273518x.A00(65750);
    public final C273418w A00 = C273518x.A00(67031);
    public final C273418w A03 = C273518x.A00(131090);
    public final List A04 = new ArrayList();
    public final ReentrantLock A05 = new ReentrantLock();

    private final List A00(C1IR c1ir) {
        C0M4 c0m4 = this.A00.A00;
        if (((C29321Iv) c0m4.get()).A07(c1ir.A01)) {
            return C24750yX.A07(c1ir);
        }
        C0M4 c0m42 = this.A02.A00;
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) c0m42.get();
        int iHashCode = c1ir.hashCode();
        String str = c1ir.A04;
        quickPerformanceLogger.markerStart(5505146, iHashCode, "TaskName", str);
        ((QuickPerformanceLogger) c0m42.get()).markerAnnotate(5505146, c1ir.hashCode(), "TaskType", c1ir.A05);
        ((QuickPerformanceLogger) c0m42.get()).markerAnnotate(5505146, c1ir.hashCode(), "InitialActiveCriticalPaths", ((C29321Iv) c0m4.get()).A03());
        List<C1IR> list = this.A04;
        int i = 0;
        for (C1IR c1ir2 : list) {
            if (C24750yX.areEqual(c1ir2.A04, str)) {
                i = c1ir2.A00 + 1;
                c1ir2.A00 = i;
            }
        }
        c1ir.A00 = i;
        if (i > 0) {
            ((QuickPerformanceLogger) c0m42.get()).markerAnnotate(5505146, c1ir.hashCode(), "ExistingTaskCountInQueue", String.valueOf(c1ir.A00));
        }
        list.add(c1ir);
        ((QuickPerformanceLogger) c0m42.get()).markerAnnotate(5505146, c1ir.hashCode(), "CurrentQueueSize", String.valueOf(list.size()));
        return C17700kr.A00;
    }

    public static final void A01(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1IR c1ir = (C1IR) it.next();
            c1ir.A03.submit(c1ir.A02);
        }
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0103: INVOKE (r4 I:java.util.concurrent.locks.ReentrantLock) VIRTUAL call: java.util.concurrent.locks.ReentrantLock.unlock():void A[MD:():void (c)], block:B:125:0x0103 */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ListenableFuture A02(FbUserSession fbUserSession, C1IR c1ir, String str) {
        ReentrantLock reentrantLockUnlock;
        C24750yX.A0G(fbUserSession, 0);
        if (((C29321Iv) this.A00.A00.get()).A07(c1ir.A01)) {
            AnonymousClass469 anonymousClass469 = c1ir.A03;
            C1E4 c1e4 = c1ir.A02;
            anonymousClass469.submit(c1e4);
            return c1e4;
        }
        Object obj = null;
        boolean z = false;
        try {
            if (str.equals("KeepExisting")) {
                ReentrantLock reentrantLock = this.A05;
                reentrantLock.lock();
                List list = this.A04;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        C1IR c1ir2 = (C1IR) it.next();
                        C24750yX.A0G(c1ir2, 0);
                        if (C24750yX.areEqual(c1ir2.A06, c1ir.A06)) {
                            boolean z2 = true;
                            if (!C24750yX.areEqual(c1ir2.A04, c1ir.A04)) {
                                z2 = false;
                            }
                            if (z2) {
                                z = true;
                                break;
                            }
                        }
                    }
                }
                List listA00 = !z ? A00(c1ir) : C17700kr.A00;
                reentrantLock.unlock();
                A01(listA00);
                if (z) {
                    return C1FJ.A01;
                }
            } else {
                boolean zEquals = str.equals("ReplaceExisting");
                ReentrantLock reentrantLock2 = this.A05;
                if (zEquals) {
                    reentrantLock2.lock();
                    List list2 = this.A04;
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        C1IR c1ir3 = (C1IR) next;
                        C24750yX.A0G(c1ir3, 0);
                        if (C24750yX.areEqual(c1ir3.A06, c1ir.A06)) {
                            boolean z3 = true;
                            if (!C24750yX.areEqual(c1ir3.A04, c1ir.A04)) {
                                z3 = false;
                            }
                            if (z3) {
                                obj = next;
                                break;
                            }
                        }
                    }
                    if (obj != null) {
                        list2.remove(obj);
                    }
                    long jNow = ((C0Js) this.A01.A00.get()).now();
                    List listA002 = A00(c1ir);
                    reentrantLock2.unlock();
                    A01(listA002);
                    if (obj != null) {
                        C273418w.A0C(this.A02).markerEnd(5505146, obj.hashCode(), (short) 105, jNow, TimeUnit.MILLISECONDS);
                        ((C1IR) obj).A02.cancel(false);
                    }
                } else {
                    reentrantLock2.lock();
                    List listA003 = A00(c1ir);
                    reentrantLock2.unlock();
                    A01(listA003);
                }
            }
            return c1ir.A02;
        } catch (Throwable th) {
            reentrantLockUnlock.unlock();
            throw th;
        }
    }

    public final ListenableFuture A03(C1IR c1ir, String str) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        return A02(C1BN.A06(interfaceC90234Iy), c1ir, str);
    }

    @Override // p000X.AnonymousClass491
    public void Byy(SparseBooleanArray sparseBooleanArray, Integer num) {
        C24750yX.A0G(num, 1);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (num == C0RG.A01 && ((C4MQ) this.A03.A00.get()).Ac4(18310948821424418L)) {
            return;
        }
        boolean z = num == C0RG.A0N;
        ArrayList arrayList = new ArrayList();
        ReentrantLock reentrantLock = this.A05;
        reentrantLock.lock();
        try {
            Iterator it = this.A04.iterator();
            while (it.hasNext()) {
                C1IR c1ir = (C1IR) it.next();
                C0M4 c0m4 = this.A00.A00;
                if (((C29321Iv) c0m4.get()).A07(c1ir.A01)) {
                    if (z) {
                        ((QuickPerformanceLogger) this.A02.A00.get()).markerTag(5505146, c1ir.hashCode(), "WasTimeoutTriggered");
                    }
                    C0M4 c0m42 = this.A02.A00;
                    ((QuickPerformanceLogger) c0m42.get()).markerAnnotate(5505146, c1ir.hashCode(), "FinalActiveCriticalPaths", ((C29321Iv) c0m4.get()).A03());
                    ((QuickPerformanceLogger) c0m42.get()).markerEnd(5505146, c1ir.hashCode(), (short) 2);
                    arrayList.add(c1ir);
                    it.remove();
                }
            }
            reentrantLock.unlock();
            A01(arrayList);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
