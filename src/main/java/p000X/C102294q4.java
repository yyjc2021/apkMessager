package p000X;

import android.os.RemoteException;
import android.util.Log;
import androidx.room.IMultiInstanceInvalidationService;
import androidx.room.TriggerBasedInvalidationTracker;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function0;

/* renamed from: X.4q4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C102294q4 extends C0L1 implements Function0 {
    public C102294q4(Object obj) {
        super(0, obj, C79B.class, "onClosed", "onClosed()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        String str;
        C79B c79b = (C79B) this.receiver;
        C4D0 c4d0 = c79b.A05;
        if (c4d0 == null) {
            str = "coroutineScope";
        } else {
            AbstractC42831uN.A04(null, c4d0);
            CXd cXd = c79b.A03().A01;
            if (cXd != null && cXd.A08.compareAndSet(false, true)) {
                C102364qE c102364qE = cXd.A05;
                C27085Coc c27085Coc = cXd.A06;
                C24750yX.A0G(c27085Coc, 0);
                ReentrantLock reentrantLock = c102364qE.A06;
                reentrantLock.lock();
                try {
                    CTh cTh = (CTh) c102364qE.A05.remove(c27085Coc);
                    if (cTh != null) {
                        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = c102364qE.A03;
                        int[] iArr = cTh.A02;
                        C24750yX.A0G(iArr, 0);
                        if (triggerBasedInvalidationTracker.A01.A01(iArr)) {
                            C44832L7p c44832L7p = new C44832L7p(c102364qE, null, 26);
                            Thread.interrupted();
                            AbstractC102924rJ.A00(C0AR.A00, new C186478q6(null, c44832L7p));
                        }
                    }
                    try {
                        IMultiInstanceInvalidationService iMultiInstanceInvalidationService = cXd.A04;
                        if (iMultiInstanceInvalidationService != null) {
                            iMultiInstanceInvalidationService.DGp(cXd.A03, cXd.A00);
                        }
                    } catch (RemoteException e) {
                        Log.w("ROOM", "Cannot unregister multi-instance invalidation callback", e);
                    }
                    cXd.A01.unbindService(cXd.A02);
                } finally {
                    reentrantLock.unlock();
                }
            }
            C4q7 c4q7 = c79b.A01;
            if (c4q7 != null) {
                c4q7.A05.close();
                return C0Es.A00;
            }
            str = "connectionManager";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
