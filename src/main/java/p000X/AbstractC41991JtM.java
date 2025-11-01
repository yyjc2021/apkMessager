package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.JtM */
/* loaded from: classes8.dex */
public abstract class AbstractC41991JtM {
    public static final Map A00 = C18N.A10();
    public static final C06E A01 = new C06E();
    public static final long A02 = TimeUnit.SECONDS.toMillis(30);

    public static final void A00() {
        long jNow = AwakeTimeSinceBootClock.INSTANCE.now();
        while (true) {
            C06E c06e = A01;
            if (c06e.isEmpty() || jNow - ((JAA) c06e.A0P()).A00 <= A02) {
                return;
            } else {
                c06e.removeFirst();
            }
        }
    }

    public static final void A01(Integer num, Object obj, String str) {
        C24750yX.A0G(obj, 1);
        Map map = A00;
        synchronized (map) {
            long jNow = AwakeTimeSinceBootClock.INSTANCE.now();
            J9G j9g = new J9G();
            j9g.A01 = str;
            j9g.A00 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            List list = (List) AbstractC165637oT.A0u(j9g, map);
            J9F j9f = new J9F();
            j9f.A01 = obj;
            j9f.A00 = jNow;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            list.add(j9f);
        }
    }

    public static final void A02(Integer num, String str, long j) {
        C06E c06e = A01;
        synchronized (c06e) {
            JAA jaa = new JAA();
            jaa.A03 = str;
            jaa.A00 = j;
            jaa.A01 = false;
            jaa.A02 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c06e.add(jaa);
            A00();
        }
    }

    public static final void A03(Integer num, String str, long j) {
        C06E c06e = A01;
        synchronized (c06e) {
            Boolean boolA0K = AnonymousClass001.A0K();
            JAA jaa = new JAA();
            jaa.A03 = str;
            jaa.A00 = j;
            jaa.A01 = boolA0K;
            jaa.A02 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c06e.add(jaa);
            A00();
        }
    }
}
