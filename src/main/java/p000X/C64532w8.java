package p000X;

import com.facebook.quicklog.QuickEventImpl;
import com.facebook.traffic.monitor.api.ITrafficTransportMonitor;
import com.facebook.traffic.nts.TasosInterface;
import com.facebook.traffic.nts.tasos.bwemanager.BWEManagerV2;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;

/* renamed from: X.2w8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C64532w8 extends AbstractC882549g {
    public ITrafficTransportMonitor A00;

    @Override // p000X.AbstractC882549g
    public /* bridge */ /* synthetic */ Object A02() {
        return new C3EV();
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        BWEManagerV2 bWEManager;
        Long bandwidthEstimate;
        if (obj != null && obj2 != null) {
            UUID markerInstanceUuid = this.A00.getMarkerInstanceUuid(quickEventImpl.getMarkerId(), quickEventImpl.A02);
            if (markerInstanceUuid != null) {
                quickEventImpl.B04().A07("event_instance_uuid", markerInstanceUuid.toString());
            }
            TasosInterface tasosInterface = TasosInterface.Companion._instance;
            if (tasosInterface != null && (bWEManager = tasosInterface.getBWEManager()) != null && (bandwidthEstimate = bWEManager.getFbImageEstimateSnapshot().getBandwidthEstimate()) != null) {
                quickEventImpl.B04().A05(AbstractC93724aA.A00(1630), bandwidthEstimate);
            }
        }
        return C1FJ.A01;
    }

    @Override // p000X.C4J1
    public String B84() {
        return "traffic_transport_monitor_metadata";
    }

    @Override // p000X.C4J1
    public int B85() {
        return 62;
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return C3EV.class;
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return c31081Rc.A09;
    }
}
