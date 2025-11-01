package p000X;

import android.os.Process;
import com.facebook.fury.context.ReqContext;
import com.facebook.litho.ComponentsSystrace;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;

/* renamed from: X.23e */
/* loaded from: classes2.dex */
public abstract class AbstractC465823e {
    /* JADX WARN: Removed duplicated region for block: B:228:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0284 A[Catch: all -> 0x02e4, TRY_ENTER, TryCatch #4 {, blocks: (B:230:0x0018, B:231:0x001c, B:233:0x0022, B:235:0x002c, B:237:0x0032, B:367:0x0284, B:369:0x028c, B:371:0x0292, B:405:0x02dd, B:406:0x02e3, B:240:0x0039, B:242:0x0040, B:404:0x02d6), top: B:413:0x0018 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C2G6 A00(C4BD c4bd, Object obj, List list, int i) {
        boolean z;
        C4BD c4bd2;
        boolean z2;
        int iIntValue;
        int threadPriority;
        boolean z3;
        C2G6 c2g6;
        ReqContext reqContextA01;
        Function1 c29713Dx6;
        AtomicInteger atomicInteger;
        int i2;
        ReqContext reqContextA04;
        C24750yX.A0G(list, 1);
        C24750yX.A0G(obj, 3);
        if (i == 0 || i == 2 || i == 4) {
            z = true;
        } else {
            z = false;
            if (i == 6) {
            }
        }
        synchronized (obj) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    c4bd2 = (C4BD) it.next();
                    if (!c4bd2.A08 && c4bd2.A07(c4bd) && c4bd2.A08(z)) {
                        break;
                    }
                } else {
                    c4bd2 = c4bd;
                    if (!c4bd.A08(z)) {
                        throw AnonymousClass001.A0T("Failed to register to tree future");
                    }
                    list.add(c4bd);
                }
            }
        }
        int iMyTid = Process.myTid();
        AtomicInteger atomicInteger2 = c4bd2.A03;
        if (atomicInteger2.compareAndSet(-1, iMyTid)) {
            c4bd2.A00.run();
        }
        int i3 = atomicInteger2.get();
        boolean z4 = i3 != iMyTid;
        RunnableFuture runnableFuture = c4bd2.A00;
        try {
            if (!runnableFuture.isDone() && z4) {
                z2 = true;
                if (!AbstractC42311tU.A01() && i != 0 && i != 2 && i != 4 && i != 6) {
                    Integer num = C0RG.A01;
                    C24750yX.A0G(num, 1);
                    c2g6 = new C2G6(null, num, 4);
                }
                synchronized (obj) {
                    AtomicInteger atomicInteger3 = c4bd2.A02;
                    if (atomicInteger3.decrementAndGet() < 0) {
                        throw AnonymousClass001.A0P("TreeFuture ref count is below 0");
                    }
                    if (atomicInteger3.get() == 0) {
                        c4bd2.A06();
                        list.remove(c4bd2);
                    }
                }
                return c2g6;
            }
            z2 = false;
            if (AbstractC42311tU.A01() && z2) {
                if (c4bd2.A04 && ((i2 = (atomicInteger = c4bd2.A01).get()) == 0 ? atomicInteger.compareAndSet(0, 1) || atomicInteger.get() == 1 : i2 != 2)) {
                    AbstractC465923f.A00("Litho.TreeFuture.Interrupt", new C22373AkZ(c4bd2.A05(), 14), c4bd2.A02());
                    C29651Kg c29651Kg = AbstractC29661Kh.A00;
                    if (c29651Kg == null) {
                        reqContextA04 = null;
                    } else {
                        reqContextA04 = C03H.A04("interruptCalculate", ((C45q) c29651Kg).A00);
                        reqContextA04.close();
                    }
                    c4bd2.A07 = reqContextA04;
                }
                int iMin = AnonymousClass050.enableRaisePriorityToMain ? Math.min(Process.getThreadPriority(iMyTid), -4) : -4;
                C0CN c0cn = new C0CN();
                c0cn.element = iMin;
                threadPriority = Process.getThreadPriority(i3);
                while (true) {
                    int i4 = c0cn.element;
                    if (i4 >= threadPriority) {
                        break;
                    }
                    try {
                        AbstractC13400bm.A01(i3, i4, -495212286);
                        break;
                    } catch (SecurityException unused) {
                        c0cn.element++;
                    }
                }
                int i5 = c0cn.element;
                if (i5 == threadPriority) {
                    c29713Dx6 = new C22530An9(threadPriority, iMin);
                } else {
                    if (i5 > iMin) {
                        c29713Dx6 = new C29713Dx6(c0cn, threadPriority, iMin, 0);
                    }
                    iIntValue = Integer.valueOf(c0cn.element).intValue();
                    z3 = true;
                    if (threadPriority == iIntValue) {
                    }
                    if (z4) {
                        boolean z5 = true;
                        if (ComponentsSystrace.A00.Bc3()) {
                            try {
                                C4BD.A01(c4bd2, "get");
                                C4BD.A01(c4bd2, "wait");
                            } catch (InterruptedException e) {
                                if (1 != 0) {
                                    ComponentsSystrace.A00();
                                }
                                throw C18Q.A0I(e);
                            } catch (CancellationException e2) {
                                if (1 != 0) {
                                    ComponentsSystrace.A00();
                                }
                                throw C18Q.A0I(e2);
                            } catch (ExecutionException e3) {
                                if (1 != 0) {
                                    ComponentsSystrace.A00();
                                }
                                throw C18Q.A0I(e3);
                            }
                        } else {
                            z5 = false;
                        }
                        if (i3 != iMyTid) {
                            AbstractC465923f.A00("Litho.TreeFuture.Wait", new C22385Akl(c4bd2.A05(), i3, 0), c4bd2.A02());
                        }
                        Object c2g62 = runnableFuture.get();
                        C24750yX.A0C(c2g62);
                        InterfaceC88704Bn interfaceC88704Bn = ((C2G6) c2g62).A00;
                        if (interfaceC88704Bn != null) {
                            boolean z6 = interfaceC88704Bn.BZo();
                            if (i3 == iMyTid) {
                                if (z6) {
                                    AbstractC465923f.A00("Litho.TreeFuture.GetPartial", new C22373AkZ(c4bd2.A05(), 13), c4bd2.A02());
                                } else {
                                    AbstractC465923f.A00("Litho.TreeFuture.Get", new C22373AkZ(c4bd2.A05(), 12), c4bd2.A02());
                                }
                            }
                            if (z5) {
                                ComponentsSystrace.A00();
                            }
                            if (z3) {
                                try {
                                    int threadPriority2 = Process.getThreadPriority(i3);
                                    if (threadPriority2 == iIntValue || !AnonymousClass050.enablePreventPriorityResetWhenExternallyModified) {
                                        AbstractC13400bm.A01(i3, threadPriority, 1595353114);
                                        if (threadPriority2 != iIntValue) {
                                            AbstractC82113rT.A00(C1HA.A02, "TreeFuturePriorityInversion", new C82103rS(threadPriority, iIntValue, threadPriority2), -1);
                                        }
                                    }
                                } catch (IllegalArgumentException unused2) {
                                    AbstractC82113rT.A00(C1HA.A02, "TreeFuturePriorityInversion", C75003cK.A00, -1);
                                } catch (SecurityException unused3) {
                                    AbstractC82113rT.A00(C1HA.A02, "TreeFuturePriorityInversion", C75013cL.A00, -1);
                                }
                            }
                            if (c4bd2.A01.get() == 1 && z6) {
                                if (AbstractC42311tU.A01()) {
                                    Object obj2 = c4bd2.A06;
                                    C29651Kg c29651Kg2 = AbstractC29661Kh.A00;
                                    ReqContext reqContextA012 = (c29651Kg2 == null || obj2 == null || !(obj2 instanceof ReqContext)) ? null : C03H.A01((ReqContext) obj2, "continuePartial", ((C45q) c29651Kg2).A00);
                                    c4bd2.A06 = null;
                                    try {
                                        int iA02 = c4bd2.A02();
                                        String strA05 = c4bd2.A05();
                                        AbstractC465923f.A00("Litho.TreeFuture.Resume", new C22373AkZ(strA05, 15), iA02);
                                        InterfaceC88704Bn interfaceC88704BnA04 = c4bd2.A04(interfaceC88704Bn);
                                        C24750yX.A0G(interfaceC88704BnA04, 0);
                                        c2g62 = new C2G6(interfaceC88704BnA04, C0RG.A00, 8);
                                        AbstractC465923f.A00("Litho.TreeFuture.Get", new C22373AkZ(strA05, 12), iA02);
                                        AbstractC29661Kh.A00(reqContextA012);
                                    } catch (Throwable th) {
                                        try {
                                            if (AbstractC29661Kh.A00 != null && reqContextA012 != null) {
                                                C03H.A05(reqContextA012, th);
                                            }
                                            throw th;
                                        } catch (Throwable th2) {
                                            AbstractC29661Kh.A00(reqContextA012);
                                            throw th2;
                                        }
                                    }
                                } else {
                                    Integer num2 = C0RG.A0C;
                                    C24750yX.A0G(num2, 1);
                                    c2g62 = new C2G6(null, num2, 4);
                                    Object obj3 = c4bd2.A07;
                                    C29651Kg c29651Kg3 = AbstractC29661Kh.A00;
                                    if (c29651Kg3 == null || obj3 == null || !(obj3 instanceof ReqContext)) {
                                        reqContextA01 = null;
                                    } else {
                                        reqContextA01 = C03H.A01((ReqContext) obj3, "offerPartial", ((C45q) c29651Kg3).A00);
                                        reqContextA01.close();
                                    }
                                    c4bd2.A06 = reqContextA01;
                                    c4bd2.A07 = null;
                                }
                            }
                            if (z5) {
                                ComponentsSystrace.A00();
                            }
                            synchronized (c4bd2) {
                                try {
                                    if (c4bd2.A08) {
                                        Integer num3 = C0RG.A0N;
                                        C24750yX.A0G(num3, 1);
                                        c2g6 = new C2G6(null, num3, 4);
                                    } else {
                                        c2g6 = (C2G6) c2g62;
                                    }
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                            }
                        }
                    }
                    synchronized (obj) {
                    }
                }
                AbstractC82113rT.A00(C1HA.A02, "ThreadUtilsPriorityInversion", c29713Dx6, -1);
                iIntValue = Integer.valueOf(c0cn.element).intValue();
                z3 = true;
                if (threadPriority == iIntValue) {
                }
                if (z4) {
                }
                synchronized (obj) {
                }
            } else {
                iIntValue = 0;
                threadPriority = 0;
            }
            if (z4) {
            }
            synchronized (obj) {
            }
        } finally {
        }
        z3 = false;
    }
}
