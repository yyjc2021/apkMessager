package p000X;

import android.location.LocationManager;
import android.os.Looper;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes9.dex */
public final class OBE implements Runnable {
    public static final String __redex_internal_original_name = "AndroidPlatformFbLocationManager$startLocationOperation$2";
    public final /* synthetic */ C46174Lsj A00;
    public final /* synthetic */ Set A01;

    public OBE(C46174Lsj c46174Lsj, Set set) {
        this.A00 = c46174Lsj;
        this.A01 = set;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0044 A[Catch: all -> 0x0075, TRY_ENTER, TryCatch #1 {, blocks: (B:4:0x0005, B:6:0x000d, B:7:0x0011, B:9:0x0017, B:11:0x0021, B:13:0x0025, B:15:0x0029, B:17:0x0031, B:18:0x0035, B:28:0x004d, B:30:0x0055, B:24:0x0044, B:26:0x0048, B:31:0x005f, B:33:0x0065, B:35:0x0069, B:37:0x0072, B:20:0x003b, B:22:0x003f), top: B:45:0x0005, inners: #0 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        LocationManager locationManager;
        C59512ms c59512ms;
        C46174Lsj c46174Lsj = this.A00;
        Set set = this.A01;
        synchronized (c46174Lsj) {
            if (c46174Lsj.A06.get()) {
                Iterator it = set.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String str = (String) it.next();
                    C48202Mvr c48202Mvr = c46174Lsj.A01;
                    if (c48202Mvr != null && !c48202Mvr.A08 && (c59512ms = c46174Lsj.A09) != null && C59512ms.A01(c59512ms) != C0RG.A00) {
                        c46174Lsj.A0B();
                        break;
                    }
                    if (c46174Lsj.A0B.A05 != null) {
                        C48202Mvr c48202Mvr2 = ((NPn) c46174Lsj).A02;
                        if (c48202Mvr2 != null && c48202Mvr2.A0A) {
                            C48202Mvr c48202Mvr3 = c46174Lsj.A01;
                            if (c48202Mvr3 == null || c48202Mvr3.A02 != 1) {
                                c46174Lsj.A04 = "ContinuousSubscription";
                                if (c48202Mvr3 != null && (locationManager = c46174Lsj.A00) != null) {
                                    AbstractC12440a2.A02(c46174Lsj.A03, locationManager, str, c48202Mvr3.A03);
                                }
                            }
                        }
                        c46174Lsj.A04 = "SingleSubscription";
                        LocationManager locationManager2 = c46174Lsj.A00;
                        if (locationManager2 != null) {
                            NRK nrk = c46174Lsj.A03;
                            C0ET.A00();
                            locationManager2.requestSingleUpdate(str, nrk, (Looper) null);
                        }
                    }
                }
            }
        }
    }
}
