package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkerWrapper;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;

/* renamed from: X.4qn */
/* loaded from: classes4.dex */
public final class C102684qn implements InterfaceC161327gw {
    public static final String A0B = C101804pE.A00("Processor");
    public Context A00;
    public WorkDatabase A02;
    public InterfaceC161337gx A03;
    public C101944pS A08;
    public Map A04 = new HashMap();
    public Map A05 = new HashMap();
    public Set A07 = new HashSet();
    public final List A0A = new ArrayList();
    public PowerManager.WakeLock A01 = null;
    public final Object A09 = new Object();
    public Map A06 = new HashMap();

    public C102684qn(Context appContext, C101944pS configuration, WorkDatabase workTaskExecutor, InterfaceC161337gx workDatabase) {
        this.A00 = appContext;
        this.A08 = configuration;
        this.A03 = workDatabase;
        this.A02 = workTaskExecutor;
    }

    public static WorkerWrapper A00(C102684qn c102684qn, String str) {
        Map map = c102684qn.A05;
        WorkerWrapper workerWrapper = (WorkerWrapper) map.remove(str);
        boolean z = true;
        if (workerWrapper == null) {
            z = false;
            workerWrapper = (WorkerWrapper) c102684qn.A04.remove(str);
        }
        c102684qn.A06.remove(str);
        if (!z) {
            return workerWrapper;
        }
        synchronized (c102684qn.A09) {
            if (map.isEmpty()) {
                Context context = c102684qn.A00;
                Intent intentA0E = C18N.A0E(context, ServiceC45032LLa.class);
                intentA0E.setAction("ACTION_STOP_FOREGROUND");
                try {
                    context.startService(intentA0E);
                } catch (Throwable th) {
                    C101804pE.A01();
                    Log.e(A0B, "Unable to stop foreground service", th);
                }
                PowerManager.WakeLock wakeLock = c102684qn.A01;
                if (wakeLock != null) {
                    C0HT.A01(wakeLock);
                    c102684qn.A01 = null;
                }
            }
        }
        return workerWrapper;
    }

    public void A01(OSg executionListener) {
        synchronized (this.A09) {
            this.A0A.add(executionListener);
        }
    }

    public void A02(OSg executionListener) {
        synchronized (this.A09) {
            this.A0A.remove(executionListener);
        }
    }

    public boolean A03(C5KP startStopToken, C5KQ runtimeExtras) {
        final C103674t1 c103674t1 = runtimeExtras.A00;
        String str = c103674t1.A01;
        ArrayList arrayList = new ArrayList();
        WorkDatabase workDatabase = this.A02;
        C101824pG c101824pG = (C101824pG) workDatabase.A05(new C8sB(this, arrayList, str, 0));
        if (c101824pG == null) {
            C101804pE.A01();
            Log.w(A0B, AnonymousClass001.A0Z(c103674t1, "Didn't find WorkSpec for id ", AnonymousClass001.A0k()));
            ((C102044pc) this.A03).A02.execute(new Runnable() { // from class: X.O9q
                public static final String __redex_internal_original_name = "Processor$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    C102684qn c102684qn = this.A00;
                    C103674t1 c103674t12 = c103674t1;
                    synchronized (c102684qn.A09) {
                        Iterator it = c102684qn.A0A.iterator();
                        while (it.hasNext()) {
                            ((OSg) it.next()).C3u(c103674t12, false);
                        }
                    }
                }
            });
            return false;
        }
        synchronized (this.A09) {
            if (A04(str)) {
                Set set = (Set) this.A06.get(str);
                if (((C5KQ) set.iterator().next()).A00.A00 == c103674t1.A00) {
                    set.add(runtimeExtras);
                    C101804pE.A01();
                }
                return false;
            }
            if (c101824pG.A0L == c103674t1.A00) {
                Context context = this.A00;
                C101944pS c101944pS = this.A08;
                InterfaceC161337gx interfaceC161337gx = this.A03;
                C24750yX.A0G(context, 1);
                C24750yX.A0G(c101944pS, 2);
                C24750yX.A0G(interfaceC161337gx, 3);
                Context applicationContext = context.getApplicationContext();
                C24750yX.A0C(applicationContext);
                C5KP c5kp = new C5KP();
                if (startStopToken != null) {
                    c5kp = startStopToken;
                }
                final WorkerWrapper workerWrapper = new WorkerWrapper(applicationContext, c101944pS, c5kp, workDatabase, this, c101824pG, interfaceC161337gx, arrayList);
                InterfaceC09530Lf interfaceC09530LfA02 = C0AQ.A02(((C102044pc) workerWrapper.A06).A03, new C2tq(null));
                C8q5 c8q5 = new C8q5(workerWrapper, null, 2);
                Integer num = C0RG.A00;
                C24750yX.A0G(interfaceC09530LfA02, 0);
                C24750yX.A0G(num, 1);
                final C102994rd c102994rdA00 = AbstractC102974rb.A00(new C5KT(num, interfaceC09530LfA02, c8q5));
                c102994rdA00.addListener(new Runnable() { // from class: X.5KW
                    public static final String __redex_internal_original_name = "Processor$$ExternalSyntheticLambda2";

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean zBooleanValue;
                        C102684qn c102684qn = this.A00;
                        ListenableFuture listenableFuture = c102994rdA00;
                        WorkerWrapper workerWrapper2 = workerWrapper;
                        try {
                            zBooleanValue = ((Boolean) listenableFuture.get()).booleanValue();
                        } catch (InterruptedException | ExecutionException unused) {
                            zBooleanValue = true;
                        }
                        synchronized (c102684qn.A09) {
                            C103674t1 c103674t1A00 = AbstractC103664t0.A00(workerWrapper2.A04);
                            String str2 = c103674t1A00.A01;
                            WorkerWrapper workerWrapper3 = (WorkerWrapper) c102684qn.A05.get(str2);
                            if (workerWrapper3 == null) {
                                workerWrapper3 = (WorkerWrapper) c102684qn.A04.get(str2);
                            }
                            if (workerWrapper3 == workerWrapper2) {
                                C102684qn.A00(c102684qn, str2);
                            }
                            C101804pE.A01();
                            Iterator it = c102684qn.A0A.iterator();
                            while (it.hasNext()) {
                                ((OSg) it.next()).C3u(c103674t1A00, zBooleanValue);
                            }
                        }
                    }
                }, ((C102044pc) interfaceC161337gx).A02);
                this.A04.put(str, workerWrapper);
                HashSet hashSet = new HashSet();
                hashSet.add(runtimeExtras);
                this.A06.put(str, hashSet);
                C101804pE.A01();
                return true;
            }
            ((C102044pc) this.A03).A02.execute(new Runnable() { // from class: X.O9q
                public static final String __redex_internal_original_name = "Processor$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    C102684qn c102684qn = this.A00;
                    C103674t1 c103674t12 = c103674t1;
                    synchronized (c102684qn.A09) {
                        Iterator it = c102684qn.A0A.iterator();
                        while (it.hasNext()) {
                            ((OSg) it.next()).C3u(c103674t12, false);
                        }
                    }
                }
            });
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A04(String workSpecId) {
        boolean z;
        synchronized (this.A09) {
            if (((WorkerWrapper) this.A05.get(workSpecId)) == null) {
                z = ((WorkerWrapper) this.A04.get(workSpecId)) != null;
            }
        }
        return z;
    }
}
