package p000X;

import android.os.Handler;
import android.os.Message;
import com.facebook.common.util.TriState;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.proxygen.LigerSamplePolicy;
import com.google.common.base.Preconditions;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R3Z implements InterfaceC88614Az, InterfaceC88544Ar, InterfaceC89054Dg {
    public boolean A00;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final boolean A08;
    public final C0M4 A0A;
    public final Object A0B;
    public final WeakHashMap A0C;
    public volatile boolean A0D;
    public volatile int A0E;
    public volatile boolean A0F;
    public volatile boolean A0G;
    public volatile boolean A0H;
    public final C0M4 A01 = C271818c.A00(65725);
    public final C0M4 A07 = C271818c.A00(16421);
    public final C0M4 A02 = C271818c.A00(16422);
    public final C0M4 A09 = C271818c.A00(16463);

    public R3Z() {
        C271818c c271818cA00 = C271818c.A00(148490);
        this.A05 = c271818cA00;
        this.A0A = C271918d.A00(16418);
        this.A04 = AbstractC93744aC.A0G();
        this.A0E = 0;
        this.A0B = AnonymousClass001.A0S();
        this.A0C = new WeakHashMap();
        this.A0G = false;
        this.A0F = false;
        this.A0H = false;
        this.A0D = false;
        this.A06 = C271818c.A00(148493);
        this.A03 = C271818c.A00(16475);
        C02P c02p = (C02P) C272118f.A01(131141);
        C54039Qmn c54039Qmn = (C54039Qmn) c271818cA00.get();
        QX9 qx9 = (QX9) c54039Qmn.A0A.get();
        qx9.A06 = c54039Qmn;
        qx9.A03.start();
        this.A08 = C27901Bl.A00(c02p).A01;
    }

    private int A00() {
        if (!this.A0G) {
            return 0;
        }
        if (!this.A0F) {
            return 1;
        }
        C0M4 c0m4 = this.A01;
        if (AbstractC93734aB.A0O(c0m4).A0X > 0) {
            AbstractC93734aB.A0O(c0m4).A08();
        }
        if (AbstractC93734aB.A0O(c0m4).A0E() == TriState.YES) {
            return 3;
        }
        if (this.A0H && !this.A0D) {
            return 2;
        }
        if (this.A0H) {
            return 3;
        }
        return (AbstractC93734aB.A0O(c0m4).A0X <= 0 || AbstractC93734aB.A0O(c0m4).A08() <= LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) ? 2 : 3;
    }

    public static RWX A01(C54039Qmn c54039Qmn, C4B0 c4b0, C0NH c0nh, Integer num, Runnable runnable, String str, Callable callable, ExecutorService executorService) {
        Preconditions.checkNotNull(str, "Must set a description for instrumentation!");
        Preconditions.checkState(AnonymousClass001.A1T(callable) ^ (runnable == null), "Must set exactly one of a runnable and a callable!");
        Preconditions.checkNotNull(num, "Must set a priority for a task!");
        Preconditions.checkNotNull(c54039Qmn, "Must set the implementation object");
        Preconditions.checkNotNull(executorService, "Must set an executor service!");
        Preconditions.checkNotNull(c0nh, "Must set an error reporter!");
        int andIncrement = RWX.A0A.getAndIncrement();
        Callable callableAKd = c4b0.AKd(num, runnable, str, "LWAppChoreo/p%d/%s", callable);
        RWX rwx = new RWX();
        rwx.A00 = andIncrement;
        rwx.A06 = str;
        rwx.A05 = num;
        rwx.A07 = executorService;
        rwx.A08 = C18O.A1U(num.intValue(), 1);
        rwx.A03 = new C1E4(callableAKd);
        rwx.A01 = c54039Qmn;
        rwx.A02 = c0nh;
        ReqContext reqContextA04 = C03H.A04("submit", ReqContextTypeResolver.resolveName("app_choreographer"));
        reqContextA04.close();
        rwx.A04 = reqContextA04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rwx;
    }

    public static void A02(Message message, C0M4 c0m4) {
        ((C54039Qmn) c0m4.get()).A05(message);
    }

    public static void A03(R3Z r3z) {
        boolean z;
        if (r3z.A0E != 3) {
            int iA00 = r3z.A00();
            synchronized (r3z) {
                if (iA00 > r3z.A0E) {
                    r3z.A0E = iA00;
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 0;
                messageObtain.arg1 = iA00;
                A02(messageObtain, r3z.A05);
            }
        }
    }

    private void A04(boolean z) {
        Message messageObtain;
        int i;
        if (z) {
            this.A0H = true;
            messageObtain = Message.obtain();
            i = 5;
        } else {
            if (!this.A08 && !this.A0D) {
                this.A0D = true;
                A03(this);
            }
            messageObtain = Message.obtain();
            i = 4;
        }
        messageObtain.what = i;
        A02(messageObtain, this.A05);
    }

    @Override // p000X.InterfaceC88614Az
    public void A7r(Object obj) {
        C02M.A05("LightweightAppChoreographer.addUiLoadingAsyncTask", -712185399);
        try {
            RQO rqo = new RQO(this, obj);
            synchronized (this.A0B) {
                WeakHashMap weakHashMap = this.A0C;
                boolean zIsEmpty = weakHashMap.isEmpty();
                RQO rqo2 = (RQO) weakHashMap.get(obj);
                if (rqo2 != null) {
                    ((Handler) this.A0A.get()).removeCallbacks(rqo2);
                }
                weakHashMap.put(obj, rqo);
                Handler handler = (Handler) this.A0A.get();
                this.A03.get();
                handler.postDelayed(rqo, 60000L);
                if (zIsEmpty) {
                    A04(true);
                }
            }
            this.A0H = true;
            C02M.A00(-1720159690);
        } catch (Throwable th) {
            C02M.A00(1085379214);
            throw th;
        }
    }

    @Override // p000X.InterfaceC88614Az
    public boolean BVQ() {
        A03(this);
        return this.A0E >= 3;
    }

    @Override // p000X.InterfaceC88614Az
    public boolean BYM() {
        A03(this);
        return AbstractC93734aB.A0O(this.A01).A0X > 0;
    }

    @Override // p000X.InterfaceC88614Az
    public boolean BcA() {
        boolean zA1O;
        synchronized (this.A0B) {
            zA1O = ((C1E1) this.A03.get()).A01() ? this.A00 : AnonymousClass001.A1O(this.A0C.isEmpty() ? 1 : 0);
        }
        return zA1O;
    }

    @Override // p000X.InterfaceC88544Ar
    public void Blf() {
        this.A0F = true;
        A03(this);
        ((Handler) this.A0A.get()).postDelayed(new Runnable() { // from class: X.RM2
            public static final String __redex_internal_original_name = "LightweightAppChoreographer$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                R3Z.A03(this.A00);
            }
        }, 5001L);
    }

    @Override // p000X.InterfaceC89904Hi
    public void BsI(boolean z, boolean z2) {
        int i;
        C02M.A04(Boolean.valueOf(z), Boolean.valueOf(z2), "LightweightAppChoreographer.onBusyStateChanged(isBusy = %b, isInitialState = %b)", -2124873434);
        synchronized (this.A0B) {
            if (!z2 || z) {
                try {
                    this.A00 = z;
                    A04(z);
                    i = 1307212069;
                } catch (Throwable th) {
                    C02M.A00(322980909);
                    throw th;
                }
            } else {
                i = 614487075;
            }
            C02M.A00(i);
        }
    }

    @Override // p000X.C4L2
    public void C6B() {
        C02M.A05("LightweightAppChoreographer.onFirstSignalEnded", -855560633);
        synchronized (this.A0B) {
            try {
                if (this.A08 && !this.A0D) {
                    this.A0D = true;
                    A03(this);
                }
                C02M.A00(-563720978);
            } catch (Throwable th) {
                C02M.A00(-63350873);
                throw th;
            }
        }
    }

    @Override // p000X.InterfaceC89054Dg
    public void Cd1(boolean z) {
        Message messageObtain = Message.obtain();
        messageObtain.what = z ? 7 : 6;
        A02(messageObtain, this.A05);
    }

    @Override // p000X.InterfaceC88614Az
    public void Cpi(Object obj) {
        C02M.A05("LightweightAppChoreographer.removeUiLoadingAsyncTask", 387894726);
        try {
            synchronized (this.A0B) {
                WeakHashMap weakHashMap = this.A0C;
                RQO rqo = (RQO) weakHashMap.get(obj);
                if (rqo != null) {
                    ((Handler) this.A0A.get()).removeCallbacks(rqo);
                }
                if (weakHashMap.remove(obj) != null && this.A08 && !this.A0D) {
                    this.A0D = true;
                    A03(this);
                }
                if (weakHashMap.isEmpty()) {
                    A04(false);
                }
            }
            C02M.A00(1091831654);
        } catch (Throwable th) {
            C02M.A00(-2057407069);
            throw th;
        }
    }

    @Override // p000X.InterfaceC88614Az
    public void DDn(Integer num, Runnable runnable, String str, ExecutorService executorService) {
        C4B0 c4b0 = RWX.A09;
        A00();
        this.A03.get();
        if (C1E1.A00()) {
            c4b0 = (C4B0) this.A06.get();
        }
        C0M4 c0m4 = this.A05;
        RWX rwxA01 = A01((C54039Qmn) c0m4.get(), c4b0, (C0NH) this.A04.get(), num, runnable, str, null, executorService);
        A03(this);
        Message messageObtain = Message.obtain();
        messageObtain.what = rwxA01.A08 ? 3 : 2;
        messageObtain.obj = rwxA01;
        A02(messageObtain, c0m4);
    }

    @Override // p000X.InterfaceC88614Az
    public C1E4 DDo(Integer num, Integer num2, Runnable runnable, String str) {
        Integer num3 = num;
        C4B0 c4b0 = RWX.A09;
        Integer num4 = C0RG.A00;
        ExecutorService executorService = (ExecutorService) (num2 == num4 ? this.A07 : this.A02).get();
        if (num == num4) {
            num3 = C0RG.A01;
        }
        A00();
        this.A03.get();
        if (C1E1.A00()) {
            c4b0 = (C4B0) this.A06.get();
        }
        C0M4 c0m4 = this.A05;
        RWX rwxA01 = A01((C54039Qmn) c0m4.get(), c4b0, (C0NH) this.A04.get(), num3, runnable, str, null, executorService);
        A03(this);
        Message messageObtain = Message.obtain();
        messageObtain.what = rwxA01.A08 ? 3 : 2;
        messageObtain.obj = rwxA01;
        A02(messageObtain, c0m4);
        return rwxA01.A03;
    }

    @Override // p000X.InterfaceC88614Az
    public void DDp(Integer num, Integer num2, Callable callable) {
        String strA00 = C18M.A00(2009);
        C4B0 c4b0 = RWX.A09;
        ExecutorService executorService = (ExecutorService) this.A07.get();
        A00();
        this.A03.get();
        if (C1E1.A00()) {
            c4b0 = (C4B0) this.A06.get();
        }
        C0M4 c0m4 = this.A05;
        RWX rwxA01 = A01((C54039Qmn) c0m4.get(), c4b0, (C0NH) this.A04.get(), num, null, strA00, callable, executorService);
        A03(this);
        Message messageObtain = Message.obtain();
        messageObtain.what = rwxA01.A08 ? 3 : 2;
        messageObtain.obj = rwxA01;
        A02(messageObtain, c0m4);
    }

    @Override // p000X.InterfaceC88544Ar
    public void start() {
        ((C27961Bs) ((C27951Br) this.A09.get()).A00.get()).A02(this);
        this.A0G = true;
        A03(this);
    }
}
