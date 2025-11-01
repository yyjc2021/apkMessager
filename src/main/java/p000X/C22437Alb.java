package p000X;

import android.os.RemoteException;
import android.util.Log;
import androidx.room.IMultiInstanceInvalidationService;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Alb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22437Alb extends C0L1 implements Function1 {

    /* renamed from: $t */
    public final int f910$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22437Alb(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.f910$t = i;
        if (i != 0) {
            cls = C104714vO.class;
            str = "onError(Ljava/lang/Throwable;)V";
            i2 = 0;
            i3 = 1;
            str2 = "onError";
        } else {
            cls = C102364qE.class;
            str = "notifyInvalidatedObservers(Ljava/util/Set;)V";
            i2 = 0;
            i3 = 1;
            str2 = "notifyInvalidatedObservers";
        }
        super(i3, obj, cls, str2, str, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Set setA04;
        if (this.f910$t != 0) {
            Throwable th = (Throwable) obj;
            ((C104714vO) AbstractC22356AkH.A0o(th, this)).A04.A06(th instanceof C28970Djo ? ((C28970Djo) th).dcpResultCode : MI9.A0S, null);
        } else {
            Set set = (Set) obj;
            C24750yX.A0G(set, 0);
            C102364qE c102364qE = (C102364qE) this.receiver;
            ReentrantLock reentrantLock = c102364qE.A06;
            reentrantLock.lock();
            try {
                List<CTh> listA0m = AbstractC12100Xa.A0m(c102364qE.A05.values());
                reentrantLock.unlock();
                for (CTh cTh : listA0m) {
                    int[] iArr = cTh.A02;
                    int length = iArr.length;
                    if (length != 0) {
                        int i = 0;
                        if (length != 1) {
                            C0GJ c0gj = new C0GJ();
                            int i2 = 0;
                            while (i < length) {
                                int i3 = i2 + 1;
                                if (set.contains(Integer.valueOf(iArr[i]))) {
                                    c0gj.add(cTh.A03[i2]);
                                }
                                i++;
                                i2 = i3;
                            }
                            setA04 = C0MC.A04(c0gj);
                        } else {
                            setA04 = set.contains(Integer.valueOf(iArr[0])) ? cTh.A01 : C18170lm.A00;
                        }
                    }
                    if (!setA04.isEmpty()) {
                        CXd cXd = cTh.A00.A01;
                        if (!cXd.A08.get()) {
                            try {
                                IMultiInstanceInvalidationService iMultiInstanceInvalidationService = cXd.A04;
                                if (iMultiInstanceInvalidationService != null) {
                                    iMultiInstanceInvalidationService.ACL(cXd.A00, (String[]) setA04.toArray(new String[0]));
                                }
                            } catch (RemoteException e) {
                                Log.w("ROOM", "Cannot broadcast invalidation", e);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
        return C0Es.A00;
    }
}
