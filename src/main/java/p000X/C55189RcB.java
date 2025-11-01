package p000X;

import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.RcB */
/* loaded from: classes10.dex */
public final class C55189RcB extends Thread {
    public static final String __redex_internal_original_name = "StuckSimpleWorkerDetector";
    public int A00;
    public C53707QYn A01;
    public List A02;
    public Map A03;

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws InterruptedException {
        boolean z;
        while (true) {
            List list = this.A02;
            int iA05 = AnonymousClass001.A05(list);
            if (iA05 >= 0) {
                while (true) {
                    int i = iA05 - 1;
                    try {
                        C55198RcK c55198RcK = (C55198RcK) list.get(iA05);
                        Map map = this.A03;
                        Object obj = map.get(c55198RcK);
                        OGO ogo = c55198RcK.A08;
                        if (obj != ogo || ogo == null) {
                            map.put(c55198RcK, ogo);
                        } else {
                            try {
                                z = !c55198RcK.A07;
                                c55198RcK.A07 = true;
                            } catch (Throwable th) {
                                th = th;
                                c55198RcK.A07 = true;
                            }
                            if (z) {
                                try {
                                    NjU.A01.DBJ("IG_EXECUTOR_STUCK_SIMPLE_WORKER", C18N.A0x(Locale.ENGLISH, "Background task stuck: runnableId=%d timeoutMs=%d", Arrays.copyOf(new Object[]{Integer.valueOf(ogo.A01), Integer.valueOf(this.A00)}, 2)), LocationComponentCompassEngine.SENSOR_DELAY_MICROS);
                                    QO9 qo9A00 = C53650QUu.A00();
                                    C24750yX.A0K(qo9A00, "null cannot be cast to non-null type com.instagram.common.util.concurrent.IgExecutorV2");
                                    Iterator it = qo9A00.A01.iterator();
                                    if (it.hasNext()) {
                                        it.next();
                                        th = AnonymousClass001.A0R("onStuckTask");
                                        throw th;
                                    }
                                    C53707QYn c53707QYn = c55198RcK.A02;
                                    int i2 = c55198RcK.A01;
                                    int i3 = c55198RcK.A00;
                                    List list2 = c55198RcK.A04;
                                    boolean z2 = c55198RcK.A06;
                                    String str = c55198RcK.A03;
                                    AbstractC22360AkL.A1N(c53707QYn, list2);
                                    C24750yX.A0G(str, 6);
                                    C55198RcK c55198RcK2 = new C55198RcK();
                                    c55198RcK2.A02 = c53707QYn;
                                    c55198RcK2.A01 = i2;
                                    c55198RcK2.A00 = i3;
                                    c55198RcK2.A04 = list2;
                                    c55198RcK2.A06 = z2;
                                    c55198RcK2.A03 = str;
                                    c55198RcK2.A05 = AbstractC50863Ofy.A18(i3);
                                    c55198RcK2.setName(str);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c55198RcK2.start();
                                    list.add(c55198RcK2);
                                } catch (OutOfMemoryError unused) {
                                    c55198RcK.A07 = false;
                                }
                            }
                            list.remove(c55198RcK);
                            map.remove(c55198RcK);
                        }
                    } catch (IndexOutOfBoundsException unused2) {
                    }
                    if (i >= 0) {
                        iA05 = i;
                    }
                }
            }
            try {
                Thread.sleep(this.A00);
            } catch (InterruptedException unused3) {
                return;
            }
        }
    }
}
