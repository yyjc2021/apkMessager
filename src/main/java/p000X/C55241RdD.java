package p000X;

import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* renamed from: X.RdD */
/* loaded from: classes10.dex */
public final class C55241RdD extends FutureTask {
    public final ArrayList A00;
    public final UUID A01;
    public final String A02;
    public final /* synthetic */ C53786QbC A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55241RdD(C53786QbC c53786QbC, String str, UUID uuid, Callable callable) {
        super(callable);
        this.A03 = c53786QbC;
        this.A00 = AnonymousClass001.A0t();
        C06D.A03(uuid, AbstractC10760Rg.A0Z("SessionId is null! Attempting to schedule task: ", str));
        this.A01 = uuid;
        C06D.A03(str, "OpticFutureTask cannot have a null name.");
        this.A02 = str;
    }

    private synchronized void A00(boolean z) {
        if (z) {
            C0T6.A01(this.A02, -1341607321);
        } else {
            C0T6.A00(1731813202);
        }
    }

    public synchronized void A01(final QQJ qqj) {
        C53786QbC c53786QbC;
        UUID uuid;
        Runnable runnable;
        if (isDone()) {
            final Exception exc = null;
            try {
                final Object obj = get();
                final boolean z = true;
                this.A03.A05(new Runnable() { // from class: X.RUq
                    public static final String __redex_internal_original_name = "ThreadManager$OpticFutureTask$$ExternalSyntheticLambda1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z2 = z;
                        QQJ qqj2 = qqj;
                        Object obj2 = obj;
                        Exception exc2 = exc;
                        if (z2) {
                            qqj2.A04(obj2);
                        } else if (exc2 instanceof CancellationException) {
                            qqj2.A05((CancellationException) exc2);
                        } else {
                            C06D.A02(exc2);
                            qqj2.A03(exc2);
                        }
                    }
                }, this.A01);
            } catch (InterruptedException e) {
                e = e;
                final boolean z2 = false;
                c53786QbC = this.A03;
                uuid = this.A01;
                runnable = new Runnable() { // from class: X.RUq
                    public static final String __redex_internal_original_name = "ThreadManager$OpticFutureTask$$ExternalSyntheticLambda1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z22 = z2;
                        QQJ qqj2 = qqj;
                        Object obj2 = exc;
                        Exception exc2 = e;
                        if (z22) {
                            qqj2.A04(obj2);
                        } else if (exc2 instanceof CancellationException) {
                            qqj2.A05((CancellationException) exc2);
                        } else {
                            C06D.A02(exc2);
                            qqj2.A03(exc2);
                        }
                    }
                };
                c53786QbC.A05(runnable, uuid);
            } catch (CancellationException e2) {
                final boolean z3 = false;
                c53786QbC = this.A03;
                uuid = this.A01;
                runnable = new Runnable() { // from class: X.RUq
                    public static final String __redex_internal_original_name = "ThreadManager$OpticFutureTask$$ExternalSyntheticLambda1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z22 = z3;
                        QQJ qqj2 = qqj;
                        Object obj2 = exc;
                        Exception exc2 = e2;
                        if (z22) {
                            qqj2.A04(obj2);
                        } else if (exc2 instanceof CancellationException) {
                            qqj2.A05((CancellationException) exc2);
                        } else {
                            C06D.A02(exc2);
                            qqj2.A03(exc2);
                        }
                    }
                };
                c53786QbC.A05(runnable, uuid);
            } catch (ExecutionException e3) {
                e = e3;
                final boolean z22 = false;
                c53786QbC = this.A03;
                uuid = this.A01;
                runnable = new Runnable() { // from class: X.RUq
                    public static final String __redex_internal_original_name = "ThreadManager$OpticFutureTask$$ExternalSyntheticLambda1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z222 = z22;
                        QQJ qqj2 = qqj;
                        Object obj2 = exc;
                        Exception exc2 = e;
                        if (z222) {
                            qqj2.A04(obj2);
                        } else if (exc2 instanceof CancellationException) {
                            qqj2.A05((CancellationException) exc2);
                        } else {
                            C06D.A02(exc2);
                            qqj2.A03(exc2);
                        }
                    }
                };
                c53786QbC.A05(runnable, uuid);
            }
        } else {
            this.A00.add(qqj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0037 A[Catch: all -> 0x007f, TryCatch #3 {, blocks: (B:41:0x0004, B:42:0x000e, B:43:0x0016, B:45:0x001c, B:46:0x0020, B:50:0x0031, B:52:0x0037, B:54:0x004c, B:55:0x0052, B:56:0x0056, B:58:0x005c, B:61:0x006c, B:62:0x0076, B:60:0x0061), top: B:69:0x0004, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0052 A[Catch: all -> 0x007f, TryCatch #3 {, blocks: (B:41:0x0004, B:42:0x000e, B:43:0x0016, B:45:0x001c, B:46:0x0020, B:50:0x0031, B:52:0x0037, B:54:0x004c, B:55:0x0052, B:56:0x0056, B:58:0x005c, B:61:0x006c, B:62:0x0076, B:60:0x0061), top: B:69:0x0004, inners: #3 }] */
    @Override // java.util.concurrent.FutureTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void done() {
        C53786QbC c53786QbC;
        UUID uuid;
        Runnable runnable;
        UUID uuid2 = C53786QbC.A06;
        synchronized (this) {
            ArrayList arrayList = this.A00;
            final ArrayList arrayListA0v = AnonymousClass001.A0v(arrayList);
            arrayList.clear();
            final Exception exc = null;
            try {
                final Object obj = get();
                Iterator it = arrayListA0v.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                final boolean z = true;
                this.A03.A05(new Runnable() { // from class: X.RUp
                    public static final String __redex_internal_original_name = "ThreadManager$OpticFutureTask$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z2 = z;
                        ArrayList arrayList2 = arrayListA0v;
                        Exception exc2 = exc;
                        Object obj2 = obj;
                        if (!z2 && arrayList2.isEmpty()) {
                            throw AnonymousClass001.A0U(exc2);
                        }
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            QQJ qqj = (QQJ) it2.next();
                            if (z2) {
                                qqj.A04(obj2);
                            } else if (exc2 instanceof CancellationException) {
                                qqj.A05((CancellationException) exc2);
                            } else {
                                C06D.A02(exc2);
                                qqj.A03(exc2);
                            }
                        }
                    }
                }, this.A01);
            } catch (InterruptedException e) {
                e = e;
                if (!arrayListA0v.isEmpty()) {
                    Looper looper = this.A03.A04.getLooper();
                    C06D.A02(looper);
                    if (looper.getThread() != Thread.currentThread()) {
                        AbstractC54007Qlg.A00(4, 0, e);
                    }
                    A00(false);
                }
                Iterator it2 = arrayListA0v.iterator();
                while (it2.hasNext()) {
                    it2.next();
                }
                final boolean z2 = false;
                c53786QbC = this.A03;
                uuid = this.A01;
                runnable = new Runnable() { // from class: X.RUp
                    public static final String __redex_internal_original_name = "ThreadManager$OpticFutureTask$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z22 = z2;
                        ArrayList arrayList2 = arrayListA0v;
                        Exception exc2 = e;
                        Object obj2 = exc;
                        if (!z22 && arrayList2.isEmpty()) {
                            throw AnonymousClass001.A0U(exc2);
                        }
                        Iterator it22 = arrayList2.iterator();
                        while (it22.hasNext()) {
                            QQJ qqj = (QQJ) it22.next();
                            if (z22) {
                                qqj.A04(obj2);
                            } else if (exc2 instanceof CancellationException) {
                                qqj.A05((CancellationException) exc2);
                            } else {
                                C06D.A02(exc2);
                                qqj.A03(exc2);
                            }
                        }
                    }
                };
                c53786QbC.A05(runnable, uuid);
                A00(false);
            } catch (CancellationException e2) {
                final boolean z3 = false;
                c53786QbC = this.A03;
                uuid = this.A01;
                runnable = new Runnable() { // from class: X.RUp
                    public static final String __redex_internal_original_name = "ThreadManager$OpticFutureTask$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z22 = z3;
                        ArrayList arrayList2 = arrayListA0v;
                        Exception exc2 = e2;
                        Object obj2 = exc;
                        if (!z22 && arrayList2.isEmpty()) {
                            throw AnonymousClass001.A0U(exc2);
                        }
                        Iterator it22 = arrayList2.iterator();
                        while (it22.hasNext()) {
                            QQJ qqj = (QQJ) it22.next();
                            if (z22) {
                                qqj.A04(obj2);
                            } else if (exc2 instanceof CancellationException) {
                                qqj.A05((CancellationException) exc2);
                            } else {
                                C06D.A02(exc2);
                                qqj.A03(exc2);
                            }
                        }
                    }
                };
                c53786QbC.A05(runnable, uuid);
                A00(false);
            } catch (ExecutionException e3) {
                e = e3;
                if (!arrayListA0v.isEmpty()) {
                }
            }
        }
        A00(false);
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        UUID uuid = C53786QbC.A06;
        A00(true);
        super.run();
    }

    @Override // java.util.concurrent.FutureTask
    public boolean runAndReset() {
        UUID uuid = C53786QbC.A06;
        A00(true);
        return super.runAndReset();
    }
}
