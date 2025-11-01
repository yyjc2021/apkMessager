package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.avatar.socialstickers.model.DisclaimerTriggerSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.LigerSamplePolicy;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.DAn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27857DAn {
    public LiveData A00;
    public LiveData A01;
    public MutableLiveData A02;
    public MutableLiveData A03;
    public FbUserSession A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public ThreadKey A0C;
    public DIP A0D;
    public InterfaceC30112E8y A0E;
    public InterfaceC30112E8y A0F;
    public String A0G;
    public List A0H;
    public ScheduledFuture A0I;
    public ScheduledFuture A0J;
    public boolean A0K;
    public List A0L;
    public ScheduledFuture A0M;

    public static final void A00(C27857DAn c27857DAn, String str) {
        boolean z = false;
        A01(c27857DAn, str, false);
        InterfaceC30112E8y interfaceC30112E8y = c27857DAn.A0F;
        if (interfaceC30112E8y != null) {
            AbstractC22356AkH.A1W(c27857DAn.A0J);
            c27857DAn.A0J = null;
            if (str.length() == 0) {
                A03(c27857DAn, C17700kr.A00, false, false);
            } else {
                ListenableFuture listenableFutureDCL = interfaceC30112E8y.DCL(new C195009Hp(c27857DAn.A0C, false, str));
                A03(c27857DAn, C17700kr.A00, true, false);
                C273418w.A0J(c27857DAn.A08, C28534DcO.A00(c27857DAn, 76), listenableFutureDCL);
                c27857DAn.A0J = AbstractC93754aD.A0z(c27857DAn.A0B).schedule(new RunnableC28778Dgd(c27857DAn, listenableFutureDCL), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
            }
        }
        CQ5 cq5 = (CQ5) c27857DAn.A03.getValue();
        if ((cq5 instanceof CGZ) && ((CGZ) cq5).A01) {
            z = true;
        }
        A04(c27857DAn, z);
    }

    public static final void A01(C27857DAn c27857DAn, String str, boolean z) {
        InterfaceC30112E8y interfaceC30112E8y = c27857DAn.A0E;
        if (interfaceC30112E8y != null) {
            AbstractC22356AkH.A1W(c27857DAn.A0I);
            c27857DAn.A0I = null;
            String strA00 = Cg0.A00(str);
            C17700kr c17700kr = C17700kr.A00;
            if (strA00 == null) {
                A02(c27857DAn, c17700kr, false);
                return;
            }
            A02(c27857DAn, c17700kr, true);
            SettableFuture settableFutureA03 = C71L.A03(null, (C71L) interfaceC30112E8y, null, strA00, z);
            C273418w.A0J(c27857DAn.A08, C28534DcO.A00(c27857DAn, 77), settableFutureA03);
            c27857DAn.A0I = AbstractC93754aD.A0z(c27857DAn.A0B).schedule(new RunnableC28779Dge(c27857DAn, settableFutureA03), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
        }
    }

    public static final void A02(C27857DAn c27857DAn, List list, boolean z) {
        Object obj;
        MutableLiveData mutableLiveData = c27857DAn.A02;
        Object value = mutableLiveData.getValue();
        if (!(value instanceof CGW)) {
            value = null;
        }
        if (z) {
            obj = CGX.A00;
        } else {
            if (list == null) {
                list = C17700kr.A00;
            }
            CGW cgw = new CGW();
            cgw.A00 = list;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            obj = cgw;
        }
        if (C24750yX.areEqual(value, obj)) {
            return;
        }
        AbstractC22360AkL.A13(mutableLiveData, c27857DAn.A07, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(C27857DAn c27857DAn, List list, boolean z, boolean z2) {
        boolean z3;
        CQ5 cq5 = (CQ5) c27857DAn.A03.getValue();
        c27857DAn.A0L = list;
        if (cq5 instanceof CGZ) {
            z3 = ((CGZ) cq5).A01;
        }
        c27857DAn.A05(z3, z, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(C27857DAn c27857DAn, boolean z) {
        boolean z2;
        CQ5 cq5 = (CQ5) c27857DAn.A03.getValue();
        if (cq5 instanceof CGZ) {
            z2 = ((CGZ) cq5).A02;
        }
        c27857DAn.A05(z, z2, cq5 instanceof C25832CGa);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A05(boolean z, boolean z2, boolean z3) {
        List list;
        Object obj;
        Object obj2;
        Object value;
        int length = this.A0G.length();
        if ((length == 0 && this.A0K) || (list = this.A0H) == null) {
            list = C17700kr.A00;
        }
        if (length > 0) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj3 : list) {
                if (AbstractC18130li.A0V(((C22641Ap3) obj3).A05.A04, this.A0G, true)) {
                    arrayListA0t.add(obj3);
                }
            }
            list = arrayListA0t;
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((C22641Ap3) it.next()).A06);
        }
        Iterable iterable = this.A0L;
        if (iterable == null) {
            iterable = C17700kr.A00;
        }
        ArrayList arrayListA0e = AbstractC12100Xa.A0e(iterable, arrayListA1R);
        if (z || z2) {
            CGZ cgz = new CGZ();
            cgz.A00 = arrayListA0e;
            cgz.A01 = z;
            cgz.A02 = z2;
            obj = cgz;
        } else {
            if (z3 && arrayListA0e.isEmpty()) {
                obj2 = C25832CGa.A00;
                MutableLiveData mutableLiveData = this.A03;
                value = mutableLiveData.getValue();
                if (!(value instanceof CGY)) {
                    value = null;
                }
                if (C24750yX.areEqual(value, obj2)) {
                    AbstractC22360AkL.A13(mutableLiveData, this.A07, obj2);
                    return;
                }
                return;
            }
            List listA0p = AbstractC12100Xa.A0p(arrayListA0e, 40);
            C24750yX.A0G(listA0p, 1);
            CGY cgy = new CGY();
            cgy.A00 = listA0p;
            obj = cgy;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        obj2 = obj;
        MutableLiveData mutableLiveData2 = this.A03;
        value = mutableLiveData2.getValue();
        if (!(value instanceof CGY)) {
        }
        if (C24750yX.areEqual(value, obj2)) {
        }
    }

    public final void A06() {
        ((C40979Ja9) C273418w.A0D(this.A05)).A02();
        ((C40979Ja9) C273418w.A0D(this.A05)).A04(this.A0C, null);
        A00(this, this.A0G);
    }

    public final void A07() {
        C40979Ja9 c40979Ja9 = (C40979Ja9) C273418w.A0D(this.A05);
        ThreadKey threadKey = this.A0C;
        c40979Ja9.A04(threadKey, null);
        C273418w.A0G(this.A09);
        FbUserSession fbUserSession = this.A04;
        C24750yX.A0I(fbUserSession, threadKey);
        ((C141246jD) C1C7.A02(null, fbUserSession, 67785)).A00(DisclaimerTriggerSource.StickerTrayOpen.A00, threadKey);
    }

    public final void A08(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        C273418w.A0G(((C40979Ja9) C273418w.A0D(this.A05)).A02);
        if (!C141816kF.A02()) {
            ((C40979Ja9) C273418w.A0D(this.A05)).A03(this.A0D, threadKey);
        } else {
            AbstractC42681u7.A02(null, AbstractC43031uk.A02(C0RG.A0C), new C22416AlG(threadKey, this, null, 45), AbstractC93754aD.A10(), 2);
        }
    }

    @NeverInline
    public final void A09(String str) {
        this.A0G = str;
        AbstractC22356AkH.A1W(this.A0M);
        ScheduledExecutorService scheduledExecutorServiceA0z = AbstractC93754aD.A0z(this.A0B);
        RunnableC28670Det runnableC28670Det = new RunnableC28670Det(this);
        C273418w.A0G(this.A06);
        this.A0M = scheduledExecutorServiceA0z.schedule(runnableC28670Det, 200L, TimeUnit.MILLISECONDS);
    }
}
