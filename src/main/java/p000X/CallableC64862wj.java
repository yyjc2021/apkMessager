package p000X;

import android.net.TrafficStats;
import com.facebook.device.resourcemonitor.DataUsageBytes;
import com.facebook.quicklog.QuickEventImpl;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Callable;

/* renamed from: X.2wj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class CallableC64862wj extends AbstractC882549g implements Callable {
    public static final Object A02 = ListenableFuture.class;
    public final C0M4 A00 = C271918d.A00(65773);
    public final C96864gE A01 = (C96864gE) C272118f.A01(49576);

    @NeverInline
    public CallableC64862wj() {
    }

    @Override // p000X.AbstractC882549g
    public /* bridge */ /* synthetic */ Object A02() {
        return ((C1U3) this.A00.get()).A01(this);
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(final QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        ListenableFuture listenableFuture = (ListenableFuture) obj;
        ListenableFuture listenableFuture2 = (ListenableFuture) obj2;
        C1U3 c1u3 = (C1U3) this.A00.get();
        InterfaceC162737jH interfaceC162737jH = new InterfaceC162737jH() { // from class: X.3TO
            @Override // p000X.InterfaceC162737jH
            public final void ANK(Object obj3, Object obj4) {
                QuickEventImpl quickEventImpl2 = quickEventImpl;
                DataUsageBytes dataUsageBytes = (DataUsageBytes) obj3;
                DataUsageBytes dataUsageBytes2 = (DataUsageBytes) obj4;
                long j = dataUsageBytes2.A00 - dataUsageBytes.A00;
                long j2 = dataUsageBytes2.A01 - dataUsageBytes.A01;
                quickEventImpl2.B04().A03("bytes_received", j);
                quickEventImpl2.B04().A03("bytes_transmitted", j2);
            }
        };
        if (listenableFuture != null && listenableFuture2 != null) {
            return C1E6.A05(listenableFuture, listenableFuture2).A00(new C5Xc(interfaceC162737jH, listenableFuture, listenableFuture2), c1u3.A02);
        }
        ListenableFuture listenableFuture3 = C1FJ.A01;
        C24750yX.A0C(listenableFuture3);
        return listenableFuture3;
    }

    @Override // p000X.C4J1
    public String B84() {
        return "data_usage";
    }

    @Override // p000X.C4J1
    public int B85() {
        return 11;
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return ListenableFuture.class;
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return true;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        long totalRxBytes;
        long totalTxBytes;
        try {
            totalRxBytes = TrafficStats.getTotalRxBytes();
        } catch (RuntimeException e) {
            C96864gE.A00(e);
            totalRxBytes = 0;
        }
        try {
            totalTxBytes = TrafficStats.getTotalTxBytes();
        } catch (RuntimeException e2) {
            C96864gE.A00(e2);
            totalTxBytes = 0;
        }
        return new DataUsageBytes(totalRxBytes, totalTxBytes);
    }
}
