package p000X;

import com.facebook.quicklog.QuickEventImpl;
import com.facebook.traffic.monitor.api.ITrafficTransportMonitor;
import com.google.common.util.concurrent.ListenableFuture;
import redex.C$StoreFenceHelper;

/* renamed from: X.4NT, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4NT extends AbstractC882549g {
    public final AbstractC882549g A00;

    public C4NT() {
        ITrafficTransportMonitor iTrafficTransportMonitor = (ITrafficTransportMonitor) C272118f.A01(147525);
        C64532w8 c64532w8 = new C64532w8();
        c64532w8.A00 = iTrafficTransportMonitor;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c64532w8;
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        this.A00.ANI(quickEventImpl, obj, obj2);
        return C1FJ.A01;
    }

    @Override // p000X.C4J1
    public String B84() {
        return this.A00.B84();
    }

    @Override // p000X.C4J1
    public int B85() {
        return this.A00.B85();
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return this.A00.BEY();
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return this.A00.BWv(c31081Rc);
    }
}
