package p000X;

import com.facebook.proxygen.ClientTransportMonitor;
import com.facebook.tigon.TigonXplatService;
import com.facebook.tigon.fbtigon.FBTigonService;
import com.facebook.tigon.video.MainTigonDataSourceFactory;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;

/* renamed from: X.5cI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C115675cI implements InterfaceC165427nw {
    public boolean A00;
    public boolean A01;

    @Override // p000X.InterfaceC165427nw
    public InbandTelemetryBweEstimate Asl(String str, String str2) {
        MainTigonDataSourceFactory mainTigonDataSourceFactory;
        ClientTransportMonitor clientTransportMonitor;
        InbandTelemetryBweEstimate inbandTelemetryBweEstimateNative;
        InbandTelemetryBweEstimate inbandTelemetryBweEstimate = new InbandTelemetryBweEstimate(new InbandTelemetryBweEstimate.Builder());
        synchronized (MainTigonDataSourceFactory.class) {
            mainTigonDataSourceFactory = MainTigonDataSourceFactory.A08;
        }
        if (mainTigonDataSourceFactory != null) {
            TigonXplatService tigonXplatService = (TigonXplatService) mainTigonDataSourceFactory.A06.get();
            C24750yX.A0C(tigonXplatService);
            if ((tigonXplatService instanceof FBTigonService) && (clientTransportMonitor = ((FBTigonService) tigonXplatService).getClientTransportMonitor()) != null && (inbandTelemetryBweEstimateNative = clientTransportMonitor.getInbandTelemetryBweEstimateNative(str, str2)) != null) {
                return inbandTelemetryBweEstimateNative;
            }
        }
        return inbandTelemetryBweEstimate;
    }
}
