package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import androidx.room.IMultiInstanceInvalidationCallback;
import androidx.room.IMultiInstanceInvalidationService;
import androidx.room.TriggerBasedInvalidationTracker;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CXd {
    public int A00;
    public Context A01;
    public ServiceConnection A02;
    public IMultiInstanceInvalidationCallback A03;
    public IMultiInstanceInvalidationService A04;
    public C102364qE A05;
    public C27085Coc A06;
    public String A07;
    public AtomicBoolean A08;
    public C4D0 A09;
    public InterfaceC12030Wt A0A;

    public final void A00(Intent intent) {
        if (this.A08.compareAndSet(true, false)) {
            this.A01.bindService(intent, this.A02, 1);
            C102364qE c102364qE = this.A05;
            C27085Coc c27085Coc = this.A06;
            C24750yX.A0G(c27085Coc, 0);
            TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = c102364qE.A03;
            C03R c03rA06 = triggerBasedInvalidationTracker.A06(c27085Coc.A00);
            String[] strArr = (String[]) c03rA06.first;
            int[] iArr = (int[]) c03rA06.second;
            C24750yX.A0J(iArr, strArr);
            CTh cTh = new CTh();
            cTh.A00 = c27085Coc;
            cTh.A02 = iArr;
            cTh.A03 = strArr;
            int length = iArr.length;
            int length2 = strArr.length;
            if (length != length2) {
                throw C18N.A0k();
            }
            cTh.A01 = length2 == 0 ? C18170lm.A00 : C18N.A13(strArr[0]);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ReentrantLock reentrantLock = c102364qE.A06;
            reentrantLock.lock();
            try {
                Map map = c102364qE.A05;
                if ((map.containsKey(c27085Coc) ? (CTh) C05A.A02(c27085Coc, map) : (CTh) map.put(c27085Coc, cTh)) == null) {
                    triggerBasedInvalidationTracker.A01.A00(iArr);
                }
            } finally {
                reentrantLock.unlock();
            }
        }
    }
}
