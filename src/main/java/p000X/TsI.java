package p000X;

import android.os.Handler;
import com.facebook.common.network.FbNetworkManager;
import java.io.Closeable;
import java.util.Map;

/* loaded from: classes11.dex */
public final class TsI implements Closeable {
    public int A00;
    public boolean A01 = true;
    public final SAE A02;
    public final C59202lr A03;
    public final FbNetworkManager A04;
    public final C0Js A05;
    public final boolean A06;
    public final /* synthetic */ SAD A07;

    public TsI(SAE sae, SAD sad, final C59202lr c59202lr, FbNetworkManager fbNetworkManager, C0Js c0Js, boolean z) {
        this.A07 = sad;
        this.A03 = c59202lr;
        ((Handler) c59202lr.A07.get()).post(C0w1.A01(new Runnable(this) { // from class: X.Tue
            public static final String __redex_internal_original_name = "CarrierMonitor$$ExternalSyntheticLambda1";
            public final /* synthetic */ TsI A00;

            {
                this.A00 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C59202lr c59202lr2 = c59202lr;
                TsI tsI = this.A00;
                synchronized (c59202lr2) {
                    if (c59202lr2.A02 == null) {
                        c59202lr2.A02 = new S36(c59202lr2);
                    }
                    Map map = c59202lr2.A0A;
                    boolean zIsEmpty = map.isEmpty();
                    map.put(tsI, AnonymousClass001.A0K());
                    if (zIsEmpty) {
                        ((C56952gp) c59202lr2.A08.get()).A09(c59202lr2.A02, 256);
                    }
                }
            }
        }, "CarrierMonitor", 0));
        this.A02 = sae;
        this.A04 = fbNetworkManager;
        this.A05 = c0Js;
        this.A00 = 0;
        this.A06 = z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.A01) {
            this.A01 = false;
            final C59202lr c59202lr = this.A03;
            ((Handler) c59202lr.A07.get()).post(C0w1.A01(new Runnable(this) { // from class: X.Tuf
                public static final String __redex_internal_original_name = "CarrierMonitor$$ExternalSyntheticLambda3";
                public final /* synthetic */ TsI A00;

                {
                    this.A00 = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C59202lr c59202lr2 = c59202lr;
                    TsI tsI = this.A00;
                    synchronized (c59202lr2) {
                        Map map = c59202lr2.A0A;
                        if (!AnonymousClass001.A1U(map.remove(tsI))) {
                            C18960nH.A0N("CarrierMonitor", "stopMonitoringSignalStrength for object not in list '%s'", tsI);
                        }
                        if (map.size() == 0) {
                            ((C56952gp) c59202lr2.A08.get()).A09(c59202lr2.A02, 0);
                            c59202lr2.A03 = null;
                        }
                    }
                }
            }, "CarrierMonitor", 0));
        }
    }

    public void finalize() {
        int iA03 = C0DX.A03(1743606905);
        if (this.A01) {
            close();
            C18960nH.A0F("CarrierMonitor", "finalized without close");
        }
        C0DX.A09(-2052529927, iA03);
    }
}
