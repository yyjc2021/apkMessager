package p000X;

import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.lang.Thread;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qif, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public class C53917Qif {
    public final InterfaceC55723RnO A00;

    public C53917Qif(InterfaceC55723RnO interfaceC55723RnO) {
        this.A00 = interfaceC55723RnO;
    }

    public static ThreadPoolExecutor A00(String str, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, int i, boolean z) {
        RYJ ryj = new RYJ();
        ryj.A00 = str;
        ryj.A01 = uncaughtExceptionHandler;
        ryj.A02 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i, i, LocationComponentOptions.STALE_STATE_DELAY_MS, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), ryj);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    public ExecutorService A01(Integer num) {
        C24750yX.A0G(num, 0);
        return A02(num, null);
    }

    public ExecutorService A02(Integer num, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        C24750yX.A0G(num, 0);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = uncaughtExceptionHandler;
        if (uncaughtExceptionHandler == null) {
            InterfaceC55723RnO interfaceC55723RnO = this.A00;
            C54993RWb c54993RWb = new C54993RWb();
            c54993RWb.A00 = interfaceC55723RnO;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            uncaughtExceptionHandler2 = c54993RWb;
        }
        switch (num.intValue()) {
            case 0:
            case 1:
            case 8:
            case 20:
                return A00(Q8E.A00(num), uncaughtExceptionHandler2, 2, false);
            case 2:
            case 3:
            case 4:
            case 5:
            case 15:
            case 17:
            case 18:
            default:
                throw AbstractC10760Rg.A04(AbstractC36434HSp.A00(424), Q8E.A00(num));
            case 6:
            case 7:
            case 14:
            case 16:
            case 19:
                return A00(Q8E.A00(num), uncaughtExceptionHandler2, 1, false);
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                return A00(Q8E.A00(num), uncaughtExceptionHandler2, 4, true);
        }
    }

    public ThreadPoolExecutor A03(Integer num, int i) {
        C24750yX.A0G(num, 0);
        String strA00 = Q8E.A00(num);
        InterfaceC55723RnO interfaceC55723RnO = this.A00;
        C54993RWb c54993RWb = new C54993RWb();
        c54993RWb.A00 = interfaceC55723RnO;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return A00(strA00, c54993RWb, i, false);
    }

    public C53917Qif() {
        this.A00 = null;
    }
}
